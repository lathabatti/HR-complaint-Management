package org.jsp;

import java.io.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.sql.*;

@WebServlet("/updatePage")
public class UpdatePage extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            int id = Integer.parseInt(req.getParameter("id"));

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital", "root", "root");

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM patient WHERE P_id=?");

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                out.println("<html><body>");
                out.println("<h2>Update Patient</h2>");

                // 🔥 FORM START
                out.println("<form action='updatePatient' method='post'>");

                out.println("ID: <input type='number' name='id' value='" 
                            + rs.getInt("P_id") + "' readonly><br><br>");

                out.println("Name: <input type='text' name='name' value='" 
                            + rs.getString("name") + "'><br><br>");

                out.println("Age: <input type='number' name='age' value='" 
                            + rs.getInt("age") + "'><br><br>");

                // ✅ ONLY BUTTON (NO anchor)
                out.println("<button type='submit'>Update</button>");

                out.println("</form>");

                out.println("</body></html>");
            }

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}