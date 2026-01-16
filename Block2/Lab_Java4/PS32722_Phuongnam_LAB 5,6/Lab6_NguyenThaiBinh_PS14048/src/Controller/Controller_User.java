package Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.beanutils.BeanUtils;

import DAO.DAO_User;
import Entities.User;

@WebServlet({"/Controller_User","/Controller/UserCreate","/Controller/UserUpdate","/Controller/UserDelete","/Controller/UserEdit","/Controller/UserReset"})
public class Controller_User extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private DAO_User daous = new DAO_User();
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String uri = request.getRequestURI();
		
		if(uri.contains("UserDelete")) {
			delete(request, response);
		}
		if(uri.contains("UserEdit")) {
			edit(request, response);
		}
		findAll(request, response);
		request.getRequestDispatcher("/Views/View_Bai2/user.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		response.setCharacterEncoding("UTF-8");
		request.setCharacterEncoding("UTF-8");
		
		String uri = request.getRequestURI();
		if(uri.contains("UserCreate")) {
			create(request, response);
		}
		if(uri.contains("UserUpdate")) {
			update(request, response);
		}
		if(uri.contains("UserDelete")) {
			delete(request, response);
		}
		if(uri.contains("UserEdit")) {
			edit(request, response);
		}
		if(uri.contains("UserReset")) {
			reset(request, response);
		}
		findAll(request, response);
		request.getRequestDispatcher("/Views/View_Bai2/user.jsp").forward(request, response);
	}
	
	private void findAll(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			List<User> list = daous.findAll();
			request.setAttribute("users", list);
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", "Error: "+e.getMessage());
		}
	}
	
	private void create(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			User user = new User();
			BeanUtils.populate(user, request.getParameterMap());
			
			System.out.println("id: "+user.getUserID()+"|name: "+user.getFullName()+"|pass: "+user.getPassword()+"|Role: "+user.getAdmin()+"|Email: "+user.getEmail());
			daous.insert(user);
			request.setAttribute("message", "User created Successfully!");
			
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("message", "Database Error or User existed!");
		}
	}
	
	private void update(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			User user = new User();
			BeanUtils.populate(user, request.getParameterMap());
			
			daous.update(user);
			request.setAttribute("disabled", "");
			request.setAttribute("message", "User updated Successfully!");
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("disabled", "disabled");
			request.setAttribute("message", e.getMessage());
		}
	}
	
	private void delete(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			String getID = request.getParameter("userID");
			if(getID != null) {
				daous.delete(getID);
				request.setAttribute("disabled", "");
				request.setAttribute("message", "User deleted Successfully!");
			}else {
				request.setAttribute("message", "No user selected?");
			}
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", e.getMessage());
		}
	}
	private void edit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			String getID = request.getParameter("userID");
			System.out.println("Edit: id: "+getID);
			User user = daous.findByID(getID);
			request.setAttribute("disabled", "disabled");
			request.setAttribute("user", user);
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("error", e.getMessage());
			request.setAttribute("disabled", "");
		}
	}
	private void reset(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setAttribute("user", new User());
		request.setAttribute("disabled", "");
	}
}
