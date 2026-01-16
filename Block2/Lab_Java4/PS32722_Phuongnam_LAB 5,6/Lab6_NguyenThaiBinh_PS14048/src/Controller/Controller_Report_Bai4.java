package Controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.ParameterMode;
import javax.persistence.StoredProcedureQuery;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.DAO_Favorite;
import DAO.DAO_Report;
import DAO.DAO_Video;
import Entities.Report;
import Entities.TemporaryClass;
import Entities.Video;
import Utilities.JpaUtils;

@WebServlet({"/Controller_Report_Bai4","/ControllerBai4/random-5-videos","/ControllerBai4/report-By-year"})
public class Controller_Report_Bai4 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		random5Videos(request, response);
		setYearForSelectBox(request, response);
		request.getRequestDispatcher("/Views/View_Bai4/report.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		response.setCharacterEncoding("UTF-8");
		request.setCharacterEncoding("UTF-8");
		
		String uri = request.getRequestURI();
		if(uri.contains("report-By-year")) {
			favoriteVidByYear(request, response);
		}

	}
	private void random5Videos(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			DAO_Video dao = new DAO_Video();
			List<Video> listVids = dao.rand5Vids();
			request.setAttribute("list5VidsRandom", listVids);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private void setYearForSelectBox(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			DAO_Favorite dao = new DAO_Favorite();
			List<Integer> listYear = dao.getYearForFavoriteVids();
			request.setAttribute("sendYear", listYear);		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private void favoriteVidByYear(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			Integer year = Integer.valueOf(request.getParameter("getYear"));
			System.out.println("year2 "+year);
			DAO_Video dao = new DAO_Video();
			List<TemporaryClass> list = dao.reportFavoriteByYear(year);
			for (TemporaryClass report : list) {
				System.out.println("video title: "+report.getGroup());
			}
			request.setAttribute("favVidByYear", list);	
		} catch (Exception e) {
			e.printStackTrace();
		}
		setYearForSelectBox(request, response);
		request.getRequestDispatcher("/Views/View_Bai4/report.jsp").forward(request, response);
	}
}
