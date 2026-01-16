package Bai1.Lab5;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Bai11 {
	@Test
	public void search() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		String url = "https://www.google.com.vn/";
		driver.manage().window().maximize();
		driver.get(url);
		driver.findElement(By.name("q")).sendKeys("xinh dep");
		WebElement element = driver.findElements(By.name("btnK")).get(1);
		Actions actions = new Actions(driver).click(element);
		actions.build().perform();
	}
}
