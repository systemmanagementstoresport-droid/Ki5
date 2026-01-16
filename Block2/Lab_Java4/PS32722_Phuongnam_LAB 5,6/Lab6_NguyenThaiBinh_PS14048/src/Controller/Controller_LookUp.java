package Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.DAO_User;
import DAO.DAO_Video;
import Entities.Favorite;
import Entities.User;
import Entities.Video;

/**
 * Servlet implementation class Controller_LookUp
 */
@WebServlet({"/Controller_LookUp","/Lookup/search-userID","/Lookup/search-vid-title","/Lookup/search-ppl-loved-vidID","/Classify/Favorite-or-Not"})
public class Controller_LookUp extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		request.getRequestDispatcher("/Views/View_Bai2/lookup.jsp").forward(request, response);
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		response.setCharacterEncoding("UTF-8");
		request.setCharacterEncoding("UTF-8");
		String uri = request.getRequestURI();
		if(uri.contains("search-userID")) {
			searchUserID(request, response);
		}
		if(uri.contains("search-vid-title")) {
			searchByTitle(request, response);
		}
		if(uri.contains("search-ppl-loved-vidID")) {
			searchPplLoveVidID(request, response);
		}
		if(uri.contains("Favorite-or-Not")) {
			classifyFavoriteOrNot(request, response);
		}
	}
	private void searchUserID(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String method = request.getMethod();
		
		if(method.equalsIgnoreCase("POST")) {
			try {
				String userID = request.getParameter("userID");
				
				DAO_User daous = new DAO_User();
				User user = daous.findByID(userID);
				System.out.println("name: "+user.getFullName());
				DAO_Video daovid = new DAO_Video();
				
				List<Video> favoritesVid = daovid.findFavoriteVidsByUserID(userID);
				request.setAttribute("user", user);
				request.setAttribute("favorites", favoritesVid);
				
			} catch (Exception e) {
			}
		}
		request.getRequestDispatcher("/Views/View_Bai2/lookup.jsp").forward(request, response);
		
	}
	
	private void searchByTitle(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String method = request.getMethod();
		
		if(method.equalsIgnoreCase("POST")) {
			try {
				String getTitle = request.getParameter("getTitle");
				
				DAO_Video daovid = new DAO_Video();
				System.out.println("getTitle: "+getTitle);
				List<Video> favoritesVid = daovid.findFavoriteVidsByTitle(getTitle);
				request.setAttribute("favoritesByTitle", favoritesVid);
				
			} catch (Exception e) {
			}
		}
		request.getRequestDispatcher("/Views/View_Bai2/lookup.jsp").forward(request, response);
	}
	private void searchPplLoveVidID(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String method = request.getMethod();
		
		if(method.equalsIgnoreCase("POST")) {
			try {
				String getVidID = request.getParameter("getVidID");
				
				DAO_User daous = new DAO_User();
				List<User> pplLoveVids = daous.peopleLoveVideos(getVidID);
				request.setAttribute("pplLoveVids", pplLoveVids);
				
			} catch (Exception e) {
			}
		}
		request.getRequestDispatcher("/Views/View_Bai2/lookup.jsp").forward(request, response);
	}
	
	private void classifyFavoriteOrNot(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		String method = request.getMethod();
		
		if(method.equalsIgnoreCase("POST")) {
			try {
				String favoriteStatus = request.getParameter("favorite-or-Not");
				System.out.println("loveOrNot: "+favoriteStatus);
				DAO_Video daovid = new DAO_Video();
				boolean loveOrNot = Boolean.parseBoolean(favoriteStatus);
				List<Video> favoriteOrNot = daovid.favoriteNotFavorite(loveOrNot);
				request.setAttribute("favoriteOrNot", favoriteOrNot);
				
			} catch (Exception e) {
			}
		}
		request.getRequestDispatcher("/Views/View_Bai2/lookup.jsp").forward(request, response);
	} 
}
