
package pr.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import pr.database.DBConnection;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

@WebServlet("/expiry")
public class ExpiryServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String bloodGroup = request.getParameter("bloodGroup");
        String units = request.getParameter("units");
        String expiryDate = request.getParameter("expiryDate");

        try {
            int unitCount = Integer.parseInt(units);

            if (unitCount <= 0 || !LocalDate.parse(expiryDate).isAfter(LocalDate.now())) {
                response.sendError(400, "Enter positive units and a future expiry date.");
                return;
            }

            String sql = "INSERT INTO expiry_records (blood_group, units, expiry_date) "
                       + "VALUES (?, ?, ?)";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, bloodGroup);
                ps.setInt(2, unitCount);
                ps.setString(3, expiryDate);

                ps.executeUpdate();
            }

            response.sendRedirect("expiry.html?success=1");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Unable to save expiry record.");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String sql = "SELECT * FROM expiry_records ORDER BY expiry_date";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();
             PrintWriter out = response.getWriter()) {

            while (rs.next()) {
                String date = rs.getString("expiry_date");
                String status = LocalDate.parse(date).isBefore(LocalDate.now())
                        ? "Expired" : "Valid";

                out.println("<tr>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + escape(rs.getString("blood_group")) + "</td>");
                out.println("<td>" + rs.getInt("units") + "</td>");
                out.println("<td>" + escape(date) + "</td>");
                out.println("<td>" + status + "</td>");
                out.println("</tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Unable to load expiry records.");
        }
    }

    private String escape(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
