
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

@WebServlet("/donors")
public class DonorServlet extends HttpServlet {

    // Register a new donor
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String age = request.getParameter("age");
        String bloodGroup = request.getParameter("bloodGroup");
        String contact = request.getParameter("contact");

        String sql = "INSERT INTO donors (name, age, blood_group, contact) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, Integer.parseInt(age));
            ps.setString(3, bloodGroup);
            ps.setString(4, contact);

            ps.executeUpdate();

            response.sendRedirect("donors.html?success=1");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Donor registration failed.");
        }
    }

    // Display all registered donors
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String sql = "SELECT * FROM donors ORDER BY id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();
             PrintWriter out = response.getWriter()) {

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + escape(rs.getString("name")) + "</td>");
                out.println("<td>" + rs.getInt("age") + "</td>");
                out.println("<td>" + escape(rs.getString("blood_group")) + "</td>");
                out.println("<td>" + escape(rs.getString("contact")) + "</td>");
                out.println("</tr>");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(500, "Unable to load donors.");
        }
    }

    // Prevent HTML characters in donor data from being interpreted as markup
    private String escape(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
