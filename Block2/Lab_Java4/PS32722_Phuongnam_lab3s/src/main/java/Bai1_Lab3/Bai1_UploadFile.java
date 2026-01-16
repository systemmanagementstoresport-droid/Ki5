package Bai1_Lab3;

import java.io.File;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;


/**
 * Servlet implementation class Bai1_UploadFile
 */
@MultipartConfig
@WebServlet("/bai1")
public class Bai1_UploadFile extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Bai1_UploadFile() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		 req.getRequestDispatcher("/views/Bai1/FormUpload.jsp").forward(req, resp);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		 req.setCharacterEncoding("utf-8");
	     resp.setCharacterEncoding("utf-8");
	   	// Đường dẫn thư mục tính từ gốc của website
	       File fl = new File(req.getServletContext().getRealPath("/files"));
	       if (!fl.exists()) { // Tạo nếu chưa tồn tại
	           fl.mkdir();
	       }

	       // Lưu các file upload vào thư mục files
	       Part photo = req.getPart("photo_file"); // File hình       
	       File photofile = new File(fl,photo.getSubmittedFileName());
	       photo.write(photofile.getAbsolutePath());

	       Part doc = req.getPart("doc_file"); // File tài liệu
	       File docfile = new File(fl,doc.getSubmittedFileName());
	       doc.write(docfile.getAbsolutePath());

	       // Chia sẻ cho result.jsp để hiển thị
	       req.setAttribute("img", photofile);
	       req.setAttribute("doc", docfile);
	       req.getRequestDispatcher("/views/Bai1/resultb1.jsp").forward(req, resp);
	   }
	}


