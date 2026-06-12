package org.jsp;

import java.io.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.sql.*;

@WebServlet("/findPatient")
public class FindPatientServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
    throws IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital","root","root");
            PreparedStatement ps = con.prepareStatement("SELECT * FROM patient WHERE P_id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                out.println("<html><body>");
                out.println("<h2>Patient Details</h2>");               
                out.println("<form action='updatePatient' method='post' style='display:inline;' >");
                out.println("ID:<input type='number' name='id' value='" + rs.getInt("P_id") + "' readonly><br><br>");
                out.println("Name:<input type='text' name='name' value='" + rs.getString("name") + "'><br><br>");
                out.println("Age:<input type='number' name='age' value='" + rs.getInt("age") + "'><br><br>");
                out.println("<button type='submit'>Update</button>");
                out.println("</form>");
                out.println("<form action='deletePatient' method='post' style='display:inline;'>");
                out.println("<input type='hidden' name='id' value='" + rs.getInt("P_id") + "'>");
                out.println("<button onclick=\"return confirm('Are you sure?')\">Delete</button>");
                out.println("</form>");
                out.println("<br><br>");
                out.println("<a href='homepatient.html'>Home</a>");
                out.println("</body></html>");
            } else {
                out.println("<h3>Patient Not Found</h3>");
                out.println("<a href='find.html'>Try Again</a>");
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}