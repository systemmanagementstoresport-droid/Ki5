package Controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.DAO_Report;
import Entities.Report;

/**
 * Servlet implementation class Controller_Report
 */
@WebServlet("/Controller_Report")
public class Controller_Report extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			DAO_Report dao = new DAO_Report();
			List<Report> reportList = dao.getReport();
			
			for (Report report : reportList) {
				System.out.println("VideoTile: "+report.getGroup()+"|Count: "+report.getLikes()+"|new: "+report.getNewest()+"|old: "+report.getOldest());
			}
			request.setAttribute("report", reportList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		request.getRequestDispatcher("/Views/View_Bai2/report.jsp").forward(request, response);
	}

}
