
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

@WebServlet("/donations")
public class DonationsServlet extends HttpServlet {

    // Record a donation and update inventory
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String donorId = request.getParameter("donorId");
        String bloodGroup = request.getParameter("bloodGroup");
        String units = request.getParameter("units");
        String donationDate = request.getParameter("donationDate");

        String insertSQL = "INSERT INTO donations "
                + "(donor_id, blood_group, units, donation_date) "
                + "VALUES (?, ?, ?, ?)";

        String inventorySQL = "INSERT INTO inventory (blood_group, units) "
                + "VALUES (?, ?) "
                + "ON CONFLICT(blood_group) "
                + "DO UPDATE SET units = units + excluded.units";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                throw new Exception("Database connection failed.");
            }

            con.setAutoCommit(false);

            try {
                // Check whether donor exists and blood group matches
                String checkSQL = "SELECT blood_group FROM donors WHERE id = ?";

                try (PreparedStatement check = con.prepareStatement(checkSQL)) {
                    check.setInt(1, Integer.parseInt(donorId));

                    try (ResultSet rs = check.executeQuery()) {
                        if (!rs.next()) {
                            throw new Exception("Donor ID not found.");
                        }

                        if (!bloodGroup.equals(rs.getString("blood_group"))) {
                            throw new Exception("Blood group does not match donor record.");
                        }
                    }
                }

                // Insert donation
                try (PreparedStatement ps = con.prepareStatement(insertSQL)) {
                    ps.setInt(1, Integer.parseInt(donorId));
                    ps.setString(2, bloodGroup);
                    ps.setInt(3, Integer.parseInt(units));
                    ps.setString(4, donationDate);
                    ps.executeUpdate();
                }

                // Increase blood inventory
                try (PreparedStatement ps = con.prepareStatement(inventorySQL)) {
                    ps.setString(1, bloodGroup);
                    ps.setInt(2, Integer.parseInt(units));
                    ps.executeUpdate();
                }

                con.commit();

                response.sendRedirect("donations.html?success=1");

            } catch (Exception e) {
                con.rollback();
                throw e;
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, e.getMessage());
        }
    }

    // Display donation history
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String sql = "SELECT * FROM donations ORDER BY id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();
             PrintWriter out = response.getWriter()) {

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + rs.getInt("donor_id") + "</td>");
                out.println("<td>" + escape(rs.getString("blood_group")) + "</td>");
                out.println("<td>" + rs.getInt("units") + "</td>");
                out.println("<td>" + escape(rs.getString("donation_date")) + "</td>");
                out.println("</tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Unable to load donation history.");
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
