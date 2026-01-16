package Bai2;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baithi2 {
	 private WebDriver driver;

	    @BeforeTest
	    public void setUp() throws Exception {
	       
	    	WebDriverManager.edgedriver().setup();// thiet lap driver cho trinh duyet
	        driver = new EdgeDriver();
	        driver.get("https://www.msn.com/");
	    }

	    @Test
	    public void test1() throws Exception {
	    	
	        // Locate the search box
	        WebElement searchBox = driver.findElement(By.id("q"));

	        // Enter the search term
	        searchBox.sendKeys("Tạm Biệt");

	        // Press Enter
	        searchBox.sendKeys(Keys.ENTER);

	        
	    }
}
