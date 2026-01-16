package lab1_ps32722_phuongnam;
import org.junit.runner.JUnitCore;
	import org.junit.runner.Result;
	import org.junit.runner.notification.Failure;
public class TestRunner {	
	
	 public static void main(String[] args) {
		 Result result = JUnitCore.runClasses(TestJunit.class);// kqua testcase luu tru trong đói tượng result`
	      for (Failure failure : result.getFailures()) {//lăp qua dsach cac loi (failures) trong kết quả (nếu có), và in ra thông tin về mỗi lỗi.
	         System.out.println(failure.toString());
	      }
	      System.out.println("Result=="+result.wasSuccessful());//result.wasSuccessful() để kiểm tra xem tất cả các Test Cases có thành công hay không. Kết quả (true hoặc false) sẽ được in ra màn hình.
	   
	}
}
