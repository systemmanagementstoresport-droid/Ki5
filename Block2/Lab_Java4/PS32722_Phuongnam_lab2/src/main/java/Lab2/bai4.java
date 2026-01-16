package Lab2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class bai4
 */
@WebServlet("/bai4")
public class bai4 extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   int count=0;
   Path path = Paths.get("D:/Ki5/Block2/Lab_Java4/temp/count.txt");
   
    public bai4() {
        super();
        // TODO Auto-generated constructor stub
    }
    public void init(ServletConfig config)throws ServletException {
    	try {
    		 count = Integer.parseInt(Files.readAllLines(path).get(0));

    	}catch (NumberFormatException | IOException e) {
    		e.getStackTrace();
		}
    }
    public void destroy() {
    	try {
    		Files.write(path, String.valueOf(count).getBytes(),
    				StandardOpenOption.WRITE);
			
		} catch (IOException e) {
			e.printStackTrace();
		}
    }
    
 
	  protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		    resp.setContentType("text/html;charset=utf-8");
		    resp.setCharacterEncoding("UTF-8");
		    req.setCharacterEncoding("UTF-8");
		    
		    
		    if(req.getAttribute("count") != null) {
		        count = (int) req.getAttribute("count");
		    }
		    count++;
		    req.setAttribute("count", count);
		    
		    try {
		        req.getRequestDispatcher("/views/hit-counter.jsp").forward(req, resp);
		    } catch (ServletException | IOException e) {
		        // Xử lý ngoại lệ IOException hoặc ServletException
		        e.printStackTrace();
		    }
		}


}
