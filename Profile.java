package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.*;
import javax.servlet.http.*;

public class Profile extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        String action = req.getParameter("action");
        String name = req.getParameter("name");
        String email = req.getParameter("email"); 
        String password = req.getParameter("password");
        long number = Long.parseLong(req.getParameter("number")); 
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital", "root", "root");
            // 🔹 UPDATE
            if ("update".equals(action)) {
                PreparedStatement ps = con.prepareStatement(
                        "UPDATE staff SET name=?, password=?, number=? WHERE email=?");
                ps.setString(1, name);
                ps.setString(2, password);
                ps.setLong(3, number);
                ps.setString(4, email);

                ps.executeUpdate();
                out.println("<h2>Updated Successfully</h2>");
            }

            // 🔹 DELETE
            else if ("delete".equals(action)) {

                PreparedStatement ps = con.prepareStatement(
                        "DELETE FROM staff WHERE email=?");

                ps.setString(1, email);
                ps.executeUpdate();

                out.println("<h2>Deleted Successfully</h2>");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 DISPLAY ALL PROFILES
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<html><body>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital", "root", "root");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM staff");

            while (rs.next()) {

                out.println("<form method='post'>");

                out.println("<h2>Profile</h2>");

                out.println("Name: <input type='text' name='name' value='" + rs.getString("name") + "'><br>");

                // email is PRIMARY KEY → readonly
                out.println("Email: <input type='email' name='email' value='" + rs.getString("email") + "' readonly><br>");

                out.println("Password: <input type='password' name='password' value='" + rs.getString("password") + "'><br>");

                out.println("Number: <input type='text' name='number' value='" + rs.getLong("number") + "'><br>");

                out.println("<button type='submit' name='action' value='update'>Update</button>");
                out.println("<button type='submit' name='action' value='delete'>Delete</button>");

                out.println("</form><hr>");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        out.println("</body></html>");
    }
}