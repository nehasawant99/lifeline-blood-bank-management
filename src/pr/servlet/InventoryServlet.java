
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

@WebServlet("/inventory")
public class InventoryServlet extends HttpServlet {

    // Add blood units
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String bloodGroup = request.getParameter("bloodGroup");
        String units = request.getParameter("units");

        String sql = "INSERT INTO inventory (blood_group, units) VALUES (?, ?) "
                   + "ON CONFLICT(blood_group) DO UPDATE SET units = units + excluded.units";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, bloodGroup);
            ps.setInt(2, Integer.parseInt(units));

            ps.executeUpdate();

            response.sendRedirect("inventory.html?success=1");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Unable to update blood inventory.");
        }
    }

    // Display inventory
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String sql = "SELECT blood_group, units FROM inventory ORDER BY blood_group";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();
             PrintWriter out = response.getWriter()) {

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString("blood_group") + "</td>");
                out.println("<td>" + rs.getInt("units") + "</td>");
                out.println("</tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Unable to load inventory.");
        }
    }
}
