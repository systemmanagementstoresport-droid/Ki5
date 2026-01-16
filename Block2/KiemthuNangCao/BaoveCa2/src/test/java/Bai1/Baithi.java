package Bai1;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baithi {
	private WebDriver driver;

    @BeforeTest
	public void setUp() throws Exception {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://caodang.fpt.edu.vn/wp-admin");
	}
    
    @Test
    public void test1() throws Exception {
    	
    	WebElement loginButton = driver.findElement(By.xpath("//*[@id=\"wp-submit\"]")) ;
    	//nhap vao ma sinh vien		
    	WebElement userField = driver.findElement(By.xpath("//*[@id=\"user_login\"]"));
        userField.sendKeys("PS32722");
        //nhap vao mat khau email
    	WebElement passField = driver.findElement(By.xpath("//*[@id=\"user_pass\"]")); 
    	passField.sendKeys("NawVP020904.");
    	//click login
    	loginButton.click();
    }
}//*[@id="wp-submit"]
