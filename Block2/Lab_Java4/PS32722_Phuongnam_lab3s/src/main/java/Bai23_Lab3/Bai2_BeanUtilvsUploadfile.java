package Bai23_Lab3;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.ConvertUtils;
import org.apache.commons.beanutils.converters.DateConverter;
import org.apache.commons.beanutils.converters.DateTimeConverter;

/**
 * Servlet implementation class Bai2_BeanUtilvsUploadfile
 */
@MultipartConfig
@WebServlet("/bai2")
public class Bai2_BeanUtilvsUploadfile extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.getRequestDispatcher("/views/Bai23/form.jsp").forward(req, resp);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
				try 
				{
					req.setCharacterEncoding("utf-8");
					
					DateTimeConverter dtc = new DateConverter(new Date());
					dtc.setPattern("dd/MM/yyyy");
					ConvertUtils.register(dtc, Date.class);
					
					
					Staff staff = new Staff();
					
					BeanUtils.populate(staff, req.getParameterMap());
					
					File dir = new File(req.getServletContext().getRealPath("/files"));
					if(!dir.exists()) {
						dir.mkdir();
						
					}
					
					Part photo = req.getPart("photo_file");
					File photoFile = new File(dir, photo.getSubmittedFileName());
					photo.write(photoFile.getAbsolutePath());
					
					staff.setPhoto_file(photoFile.getName());
					
					req.setAttribute("bean", staff);
					//
					String lay =Arrays.toString(staff.getHobbies());
					String catchuoi=lay.substring(1, lay.lastIndexOf("]")) +".";
					req.setAttribute("st", catchuoi);
					//
					 
				} 
				catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
				req.getRequestDispatcher("/views/Bai23/result.jsp").forward(req, resp);
			}

}
