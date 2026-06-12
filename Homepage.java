/*package org.jsp;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
@WebServlet("/home")
public class Homepage extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        HttpSession session = req.getSession(false);
        if (session == null) {
            res.sendRedirect("login.html");
            return;
        }
        String email = (String) session.getAttribute("user");
        String action = req.getParameter("action");
        String msg = req.getParameter("msg");
        out.println("<html><body>");
        if ("updated".equals(msg)) {
            out.println("<h2 style='color:green;'>Update Successful</h2>");
        }
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital", "root", "root");
            if ("profile".equals(action)) {
                PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM staff WHERE email=?");
                ps.setString(1, email);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    out.println("<form action='home' method='post'>");
                    out.println("<h2>User Details</h2>");
                    out.println("Name: <input type='text' name='name' value='" 
                            + rs.getString("name") + "'><br>");
                    out.println("Email: <input type='email' name='email' value='" 
                            + rs.getString("email") + "' readonly><br>");
                    out.println("Password: <input type='password' name='password' value='" 
                            + rs.getString("password") + "'><br>");
                    out.println("Number: <input type='text' name='number' value='" 
                            + rs.getLong("number") + "'><br><br>");
                    out.println("<button type='submit' name='action' value='update'>Update</button>");
                    out.println("</form>");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        out.println("</body></html>");
    }
      protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("update".equals(action)) {
            String name = req.getParameter("name");
            String email = req.getParameter("email");
            String password = req.getParameter("password");
            long number = Long.parseLong(req.getParameter("number"));
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/hospital", "root", "root");
                PreparedStatement ps = con.prepareStatement(
                        "UPDATE staff SET name=?, password=?, number=? WHERE email=?");
                ps.setString(1, name);
                ps.setString(2, password);
                ps.setLong(3, number);
                ps.setString(4, email);
                ps.executeUpdate();
                res.sendRedirect("home?action=profile&msg=updated");
                con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}*/

package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
@WebServlet("/home")
public class Homepage extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("staffEmail") == null) {
            res.sendRedirect("login.html");
            return;
        }
        String email = (String) session.getAttribute("staffEmail");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital", "root", "root");
            PreparedStatement ps = con.prepareStatement("SELECT * FROM staff WHERE email=?");
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                out.println("<html><body>");
                out.println("<h2>Staff Profile</h2>");      
                //out.println("<a href='homepage.html'>Go to Homepage</a><br><br>");
                out.println("<form action='home' method='post'>");
                out.println("Name: <input type='text' name='name' value='" + rs.getString("name") + "'><br><br>");
                out.println("Email: <input type='email' name='email' value='" + rs.getString("email") + "' readonly><br><br>");
                out.println("Password: <input type='password' name='password' value='" + rs.getString("password") + "'><br><br>");
                out.println("Number: <input type='text' name='number' value='" + rs.getLong("number") + "'><br><br>");
                out.println("<button type='submit'>Update</button>");
                out.println("<a href='homepage.html'>Go to Homepage</a><br><br>");
                out.println("</form>");
                out.println("</body></html>");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        long number = Long.parseLong(req.getParameter("number"));
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital", "root", "root");
            PreparedStatement ps = con.prepareStatement("UPDATE staff SET name=?, password=?, number=? WHERE email=?");
            ps.setString(1, name);
            ps.setString(2, password);
            ps.setLong(3, number);
            ps.setString(4, email);
            ps.executeUpdate();
            res.sendRedirect("homepage.html?msg=updated");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}