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

@WebServlet("/requests")
public class HospitalRequestServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String hospitalName = request.getParameter("hospitalName");
        String bloodGroup = request.getParameter("bloodGroup");
        String units = request.getParameter("units");
        String requestType = request.getParameter("requestType");

        String sql = "INSERT INTO hospital_requests "
                   + "(hospital_name, blood_group, units, request_type) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, hospitalName);
            ps.setString(2, bloodGroup);
            ps.setInt(3, Integer.parseInt(units));
            ps.setString(4, requestType);

            ps.executeUpdate();

            response.sendRedirect("requests.html?success=1");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Unable to submit hospital request.");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String sql = "SELECT * FROM hospital_requests ORDER BY id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();
             PrintWriter out = response.getWriter()) {

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + escape(rs.getString("hospital_name")) + "</td>");
                out.println("<td>" + escape(rs.getString("blood_group")) + "</td>");
                out.println("<td>" + rs.getInt("units") + "</td>");
                out.println("<td>" + escape(rs.getString("request_type")) + "</td>");
                out.println("<td>" + escape(rs.getString("status")) + "</td>");
                out.println("</tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Unable to load hospital requests.");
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
