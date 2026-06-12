package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/display")
public class DisplayServlet extends HttpServlet {

	 protected void doGet(HttpServletRequest req, HttpServletResponse res)
			    throws IOException {


        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital","root","root");

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM patient");

            out.println("<html><body>");
            out.println("<h2 align='center'>All Patients</h2>");

            out.println("<table border='1' align='center' cellpadding='10'>");

            out.println("<tr>");
            out.println("<th>ID</th><th>Name</th><th>Age</th><th colspan='2'>Operation</th>");
            out.println("</tr>");

            while (rs.next()) {

                int id = rs.getInt("P_id");
                String name = rs.getString("name");
                int age = rs.getInt("age");

                out.println("<tr>");

                out.println("<td>" + id + "</td>");
                out.println("<td>" + name + "</td>");
                out.println("<td>" + age + "</td>");

                out.println("<td>");

                out.println("<form action='updatePage' method='get'>");
                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("<input type='submit' value='Update'>");

                out.println("</form>");

                out.println("</td>");

                // DELETE
                out.println("<td>");
                out.println("<form action='deletePatient' method='post'>");
                out.println("<input type='hidden' name='id' value='" + id + "'>");
                out.println("<input type='submit' value='Delete'>");
                out.println("</form>");
                out.println("</td>");

                out.println("</tr>");
            }

            out.println("</table>");
            out.println("<br><center><a href='homepatient.html'>Home</a></center>");
            out.println("</body></html>");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}