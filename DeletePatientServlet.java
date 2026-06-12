package org.jsp;

import java.io.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.sql.*;

@WebServlet("/deletePatient")
public class DeletePatientServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        try {
            int id = Integer.parseInt(req.getParameter("id"));

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital","root","root");

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM patient WHERE P_id=?");

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                res.sendRedirect("homepatient.html");
            } else {
                res.getWriter().println("Delete Failed");
            }

            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}