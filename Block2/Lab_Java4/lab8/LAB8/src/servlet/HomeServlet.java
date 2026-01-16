package servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class HomeServlet
 */
@WebServlet({ "/home/index", "/home/about", "/home/contact" })
public class HomeServlet extends HttpServlet {

	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url = req.getRequestURI();

		if (url.contains("index")) {
			req.setAttribute("view", "/view/home/index.jsp");
		} else if (url.contains("about")) {
			req.setAttribute("view", "/view/home/about.jsp");
		} else if (url.contains("contact")) {
			req.setAttribute("view", "/view/home/contact.jsp");
		} 
		req.getRequestDispatcher("/view/layout.jsp").forward(req, resp);
	}

}
