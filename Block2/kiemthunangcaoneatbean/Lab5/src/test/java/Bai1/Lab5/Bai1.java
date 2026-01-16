package Bai1.Lab5;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Bai1 {
	
	@Test
	public void testLMS() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		String url = "https://ap.poly.edu.vn/";
		driver.manage().window().maximize();
		driver.get(url);
		
		String expected = "Trường Cao đẳng FPT Polytechnic";
		String titlle = driver.getTitle();
		if(titlle.contentEquals(expected)) {
			System.out.println("test pass");
		}else {
			System.out.println("test fail");
		}
		driver.close();
	}

}
