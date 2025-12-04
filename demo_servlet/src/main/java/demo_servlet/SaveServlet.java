package demo_servlet;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/save")
public class SaveServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String username=req.getParameter("username");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		String phone=req.getParameter("phone");
		
		PrintWriter out = res.getWriter();
			
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/user_db","root","1234");
			
			PreparedStatement ps=c.prepareStatement("Insert into user values(?,?,?,?)");
			
			ps.setString(1,username);
			
			ps.setString(2,email);
			
			ps.setString(3, password);
			
			ps.setLong(4, Long.parseLong(phone));
			
			ps.executeUpdate();
			 
		}
		catch(SQLException  | ClassNotFoundException e) 
		{
			e.printStackTrace();
		}
		
	}
}
