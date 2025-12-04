package demo_servlet;

import java.sql.*;
import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.*;

@WebServlet("/fetch")
public class FetchServlet extends GenericServlet{
	
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		String username = req.getParameter("username");
		
		PrintWriter out = res.getWriter();
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/user_db","root","1234");
			
			PreparedStatement ps= c.prepareStatement("Select * from user where USERNAME = ?");
			
			ps.setString(1, username);
			
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) 
			{
				out.print("<h1>User Name : "+rs.getString("USERNAME")+"</h1>");
				out.print("<h1>User Name : "+rs.getString("EMAIL")+"</h1>");
				out.print("<h1>User Name : "+rs.getString("PHONENUMBER")+"</h1>");
			}
		}
		catch(ClassNotFoundException | SQLException e) 
		{
			e.printStackTrace();
		}
	}
}
