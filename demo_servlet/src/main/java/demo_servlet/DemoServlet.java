package demo_servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/demo")
public class DemoServlet extends GenericServlet{
	
	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		String id=req.getParameter("id");
		String name=req.getParameter("name");
		
		PrintWriter out=res.getWriter();
		
		out.print("<h1>ID = "+id+"</h1>");
		out.print("<h1>Name = "+name+"</h1>");
		
	}
}
