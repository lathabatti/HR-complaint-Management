/*package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
//@WebServlet("/login")
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
public class Login extends HttpServlet {	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		//super.doPost(req, res);
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		PrintWriter out=res.getWriter();
		res.setContentType("text/html");
		out.println("<html>");
		out.println("<body>");	
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/hospital?user=root&password=root";
			Connection connection =DriverManager.getConnection(url);
			PreparedStatement statement=connection.prepareStatement("SELECT * FROM staff WHERE email=?");
			  statement.setString(1,email);
			  ResultSet set=statement.executeQuery();
			  if(set.next())
			  {			  
				  String user_db_Password=set.getString("password");
				  if(password.equals(user_db_Password))
				  {
					  System.out.println("login successfully");
					  HttpSession session = req.getSession();
	                    session.setAttribute("user", email);
//				      RequestDispatcher dispatcher=req.getRequestDispatcher("homepage.html");
//				      dispatcher.forward(req, res);
					  res.sendRedirect("homepage.html");
				      //res.sendRedirect("https://www.google.com/search?q=allu+arjun+photos+hd&sca_esv=44faa4fe2c212e0b&sxsrf=ANbL-n53OEAj7W53ocuxNjU5MkJsmZUfBA%3A1775546421062&ei=NbDUacm4A4ytseMP1ry0sQg&biw=654&bih=613&oq=allu+arjun+photo&gs_lp=Egxnd3Mtd2l6LXNlcnAiEGFsbHUgYXJqdW4gcGhvdG8qAggBMg4QABiABBiRAhixAxiKBTILEAAYgAQYkQIYigUyCxAAGIAEGJECGIoFMgsQABiABBiRAhiKBTIFEAAYgAQyBRAAGIAEMgUQABiABDIFEAAYgAQyBRAAGIAEMgUQABiABEiSNFAAWABwAHgBkAEAmAGXCKABlwiqAQM3LTG4AQHIAQCYAgGgAuMImAMAkgcDNy0xoAfOBbIHAzctMbgH4wjCBwM1LTHIB0WACAA&sclient=gws-wiz-serp");
				  }
				  else
				  {
					  RequestDispatcher dispatcher=req.getRequestDispatcher("login.html");
					  out.println("<h1>wrong pssword</h1>");
					  dispatcher.include(req, res);
				  }
					  
			  }else
			  {
				  RequestDispatcher dispatcher=req.getRequestDispatcher("login.html");
				  out.println("<h1>wrong email</h1>");
				  dispatcher.include(req, res);
			  }
		}catch(Exception e){
			e.printStackTrace();
		}
		
		out.println("</body>");
		out.println("</html>");
	}

}*/


package org.jsp;
import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
public class Login extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hospital", "root", "root");
            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM staff WHERE email=? AND password=?");
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                // ✅ store email in session
                HttpSession session = req.getSession();
                session.setAttribute("staffEmail", email);
                res.sendRedirect("homepage.html");// go to profile
            } else {
                res.sendRedirect("login.html");
            }
           
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}