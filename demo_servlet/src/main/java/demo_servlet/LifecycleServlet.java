package demo_servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/life")
public class LifecycleServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("This is service method");
	}
	
	@Override
	public void init() throws ServletException {
		System.out.println("This is init method");
	}
	
	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		System.out.println("This is destroy method");
	}
}
