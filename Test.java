package org.jsp;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
public class Test extends GenericServlet{
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {	
		PrintWriter out=res.getWriter();
		res.setContentType("text/html");		
		out.println("<html>");
		out.println("<body>");
		out.println("<h4>All staff memebers</h4>");
		out.println("<table border='1'>");
		out.println("<tr><th>name</th><th>email</th><th>password</th><th>number</th><th>operation</th></tr>");
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/hospital?user=root&password=root";
			Connection connection =DriverManager.getConnection(url);
			Statement statement=connection.createStatement();
			String query="SELECT * FROM staff ";
			ResultSet set=statement.executeQuery(query);			
			while(set.next())
			{
				out.println("<tr>");
				out.println("<td>"+set.getString(1)+"</td>");
				out.println("<td>"+set.getString(2)+"</td>");
				out.println("<td>"+set.getString(3)+"</td>");
				out.println("<td>"+set.getLong(4)+"</td>");
				out.println("<td>"+set.getLong(5)+"</td>");
				out.println("</tr>");						
			}		
			out.println("</table>");
		}catch(Exception e){
			e.printStackTrace();
		}
		out.println("</body>");
		out.println("</html>");
	}

}
