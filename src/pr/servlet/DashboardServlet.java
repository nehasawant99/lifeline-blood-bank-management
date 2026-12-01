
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

@WebServlet("/dashboard-stats")
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json;charset=UTF-8");

        String sql = "SELECT "
                + "(SELECT COUNT(*) FROM donors) AS donors, "
                + "(SELECT COUNT(*) FROM donations) AS donations, "
                + "(SELECT COALESCE(SUM(units), 0) FROM inventory) AS units, "
                + "(SELECT COUNT(*) FROM hospital_requests WHERE status = 'PENDING') AS pending, "
                + "(SELECT COUNT(*) FROM expiry_records) AS expiry";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();
             PrintWriter out = response.getWriter()) {

            if (rs.next()) {
                out.print("{");
                out.print("\"donors\":" + rs.getInt("donors") + ",");
                out.print("\"donations\":" + rs.getInt("donations") + ",");
                out.print("\"units\":" + rs.getInt("units") + ",");
                out.print("\"pending\":" + rs.getInt("pending") + ",");
                out.print("\"expiry\":" + rs.getInt("expiry"));
                out.print("}");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Unable to load dashboard statistics.");
        }
    }
}
