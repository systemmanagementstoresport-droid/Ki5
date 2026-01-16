/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package lab6;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.edge.EdgeDriver;
/**
 *
 * @author ADMIN
 */
public class firsttestngfile {
	WebDriver driver;
	
@BeforeTest
public void launchBroweser(){
	WebDriverManager.edgedriver().setup();
	driver = new EdgeDriver();
	String url = "https://www.tiktok.com/";
	driver.manage().window().maximize();
	driver.get(url);
           
}
  @Test
  public void lmstest() {
	  String expectedTitle = "TikTok - Make Your Day";
      String atualTitle = driver.getTitle();
      Assert.assertEquals(atualTitle, expectedTitle);
  }

@AfterTest
public void terminateBrower(){
    driver.close();
}
}

    

