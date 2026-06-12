package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class Signup  extends GenericServlet{
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		Long number=Long.parseLong(req.getParameter("number"));
		PrintWriter out=res.getWriter();
		res.setContentType("text/html");
		out.println("<html>");
		out.println("<body>");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/hospital";
			String username="root";
			String userpassword="root";
			Connection connection=DriverManager.getConnection(url,username,userpassword);
			PreparedStatement statement=connection.prepareStatement("INSERT INTO staff VALUES(?,?,?,?)");
			statement.setString(1,email);
			statement.setString(2, password);
			statement.setString(3, name);
			statement.setLong(4, number);
			statement.executeUpdate();
			out.println("<h1>Signup Successfully</h1>");
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		out.println("</body>");
		out.println("</html>");
	}
	

}
