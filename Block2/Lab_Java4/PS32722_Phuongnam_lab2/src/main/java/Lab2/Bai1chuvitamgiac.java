package Lab2;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet({"/bai1","/chuvi","/dientich"})
public class Bai1chuvitamgiac extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	req.getRequestDispatcher("/views/tinhtoan.jsp").forward(req, resp);
	super.doGet(req, resp);
}
@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	 String aParam = req.getParameter("a");
	 String bParam = req.getParameter("b");
	 String cParam = req.getParameter("c");

	 if (aParam != null && bParam != null && cParam != null) {
	     double a = Double.parseDouble(aParam);
	     double b = Double.parseDouble(bParam);
	     double c = Double.parseDouble(cParam);

	     double chuvi = a + b + c;
	     if (a + b > c && a + c > b && b + c > a) {
	         String ur = req.getRequestURI();
	         if (ur.contains("chuvi")) {
	             req.setAttribute("message", "Chu vi Co dien tich la: " + chuvi);
	         } else if (ur.contains("dientich")) {
	             double dientich = Math.sqrt(chuvi * (a + b - c) * (a - c + b) * (c + b - a)) / 4;
	             req.setAttribute("dt", "dien tich cua tam giac la: " + dientich);
	         }
	     } else {
	         req.setAttribute("message", "khong thoa man canh cua mot tam giac");
	     }
	 } else {
	     req.setAttribute("message", "Vui lòng nhập đầy đủ thông tin cho a, b, và c");
	 }

	 req.getRequestDispatcher("/views/tinhtoan.jsp").forward(req, resp);
	 super.doPost(req, resp);

}
}
