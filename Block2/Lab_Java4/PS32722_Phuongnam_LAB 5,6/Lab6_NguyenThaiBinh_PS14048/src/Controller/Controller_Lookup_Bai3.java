package Controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.beanutils.converters.DateConverter;
import org.apache.commons.beanutils.converters.DateTimeConverter;

import DAO.DAO_Video;
import Entities.Video;

@WebServlet({ "/Controller_Lookup_Bai3", "/ControllerBai3/find-By-UserID", "/ControllerBai3/find-Vid-By-Title",
		"/ControllerBai3/list-from-range", "/ControllerBai3/get-Month-List" })
public class Controller_Lookup_Bai3 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.getRequestDispatcher("/Views/View_Bai3/lookup.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		response.setCharacterEncoding("UTF-8");
		request.setCharacterEncoding("UTF-8");
		String uri = request.getRequestURI();

		if (uri.contains("find-By-UserID")) {
			findByUserID(request, response);
		}
		if (uri.contains("find-Vid-By-Title")) {
			findVideoByTitle(request, response);
		}
		if (uri.contains("list-from-range")) {
			findVideoInRange(request, response);
		}
		if(uri.contains("get-Month-List")) {
			findVideoByMonths(request, response);
		}
	}

	private void findByUserID(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			String id = request.getParameter("getUserID");
			DAO_Video dao = new DAO_Video();
			List<Video> listVideoFound = dao.findByUser(id);
			request.setAttribute("listVideoFound", listVideoFound);
		} catch (Exception e) {
			e.printStackTrace();
		}
		request.getRequestDispatcher("/Views/View_Bai3/lookup.jsp").forward(request, response);
	}

	private void findVideoByTitle(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			String vidTitle = request.getParameter("getVideoTitle");
			DAO_Video dao = new DAO_Video();
			List<Video> listVideoFound = dao.findVideoByTitle(vidTitle);
			request.setAttribute("findByTitles", listVideoFound);
		} catch (Exception e) {
			e.printStackTrace();
		}
		request.getRequestDispatcher("/Views/View_Bai3/lookup.jsp").forward(request, response);
	}

	private void findVideoInRange(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			String dateA = request.getParameter("getMinDate");
			String dateB = request.getParameter("getMaxDate");

			Date dateAConvert = new SimpleDateFormat("yyyy-MM-dd").parse(dateA);
			Date dateBConvert = new SimpleDateFormat("yyyy-MM-dd").parse(dateB);

			DAO_Video dao = new DAO_Video();
			List<Video> listVidFromRange = dao.findVideoFromRange(dateAConvert, dateBConvert);

			request.setAttribute("listVidFromRange", listVidFromRange);
		} catch (Exception e) {
			e.printStackTrace();
		}
		request.getRequestDispatcher("/Views/View_Bai3/lookup.jsp").forward(request, response);
	}

	private void findVideoByMonths(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		try {
			String[] monthList = request.getParameterValues("months");

			DAO_Video dao = new DAO_Video();
			List<Video> listVidByMonths = dao.findInMonths(monthList);
			for (Video video : listVidByMonths) {
				System.out.println("title: "+video.getTitle());
			}
			request.setAttribute("listVidByMonths", listVidByMonths);
		} catch (Exception e) {
			e.printStackTrace();
		}
		request.getRequestDispatcher("/Views/View_Bai3/lookup.jsp").forward(request, response);
	}
}
