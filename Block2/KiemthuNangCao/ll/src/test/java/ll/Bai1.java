package ll;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class Bai1 {
	WebDriver driver;
	
	@BeforeTest
	public void launchBroweser(){
//		WebDriverManager.chromedriver().setup();
		System.setProperty("webdriver.chrome.driver","C:\\nhap\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		String url = "https://ap.poly.edu.vn/";
		driver.manage().window().maximize();
		driver.get(url);
	           
	}
	  @Test
	  public void lmstest() {
		  String expectedTitle = "Hệ thống quản lý học tập Polytechnic";
	      String atualTitle = driver.getTitle();
	      Assert.assertEquals(atualTitle, expectedTitle);
	  }

	@AfterTest
	public void terminateBrower(){
	    driver.close();
	}
}
