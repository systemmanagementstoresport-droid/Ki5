package Bai2_3_form;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/bai2")
public class DangKyServlet extends HttpServlet {
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	// TODO Auto-generated method stub
	resp.setContentType("text/html;charset=utf-8");

	resp.setCharacterEncoding("UTF-8");
	req.setCharacterEncoding("UTF-8");
	req.getRequestDispatcher("/views/form.jsp").forward(req, resp);
	
	
}
@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	resp.setContentType("text/html,charset=utf-8");
	resp.setCharacterEncoding("UTF-8");
	req.setCharacterEncoding("UTF-8");String username = req.getParameter("username");
	String password = req.getParameter("password");
	String gender = req.getParameter("gender");
	String married = req.getParameter("married");
	String country = req.getParameter("country");	
	String note = req.getParameter("note");
	
	String maritalStatus = "";
	if(married == null) {
		maritalStatus = "Doc Toan Than";
	}else {
		maritalStatus = married;
	}
	req.setAttribute("username", username);
	req.setAttribute("password", password);
	req.setAttribute("gender", gender);
	req.setAttribute("married", maritalStatus);
	req.setAttribute("country", country);
	req.setAttribute("note", note);
	req.getRequestDispatcher("/views/hienthi.jsp").forward(req, resp);
	
}
	
	
}


