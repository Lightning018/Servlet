package demo_servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/static")
public class StaticServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		PrintWriter out=res.getWriter();
		String s="<html>"
				+"<body>"
				+"<h1>hi i am going to singapore</h1>"
				+"</body>"
				+"</html>";
		out.print(s);
		
	}
}																																																							