package Bai1.Lab8;

import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.annotations.BeforeClass;

import static org.testng.Assert.assertTrue;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class Bai1 {
	WebDriver driver;
	String url = "https://shopee.vn/buyer/login?next=https%3A%2F%2Fshopee.vn";
	String USER_NAME = "0886684759";
	String PASSWORD = "Nawvp020904.";
	Map<String, Object[]> testNGResults;
	HSSFWorkbook workbook;
	HSSFSheet sheet;

	@Test(priority = 1)
	public void LaunchWebsite() {
		try {
			driver.get(url);
			driver.manage().window().maximize();
			testNGResults.put("2", new Object[] { 1d, "Navigate to demo website", "Site gets opened", "Pass" });
		} catch (Exception e) {
			testNGResults.put("2", new Object[] { 1d, "Navigate to demo website", "Site gets opened", "Fail" });
			assertTrue(false);
		}
	}

	@Test(priority = 2)
	public void FillLoginDetails() {
		try {
			WebElement username = driver.findElement(By.name("loginKey"));
			username.sendKeys(USER_NAME);
			WebElement password = driver.findElement(By.name("password"));
			password.sendKeys(PASSWORD);
			Thread.sleep(1000);
			testNGResults.put("3", new Object[] { 2d, "Fill login form data username and password",
					"Login form gets filles", "Pass" });
		} catch (Exception e) {
			testNGResults.put("3", new Object[] { 2d, "Fill login form data username and password",
					"Login form gets filles", "Fail" });
			assertTrue(false);
		}
	}

	@Test(priority = 3)
	public void doLogin() {
		try {
			WebElement login = driver.findElement(By.className("ukVXpA"));
			login.click();
			Thread.sleep(1000);
			testNGResults.put("4", new Object[] { 3d, "Check Login", "Login success", "Pass" });
		} catch (Exception e) {
			testNGResults.put("4", new Object[] { 3d, "Check Login", "Login success", "Fail" });
			assertTrue(false);
		}
	}

	@BeforeClass
	public void beforeClass() {
		WebDriverManager.chromedriver().setup();
		workbook = new HSSFWorkbook();
		sheet = workbook.createSheet("testNG Result Summary");
		testNGResults = new LinkedHashMap<String, Object[]>();
		testNGResults.put("1", new Object[] { "Test Step No.", "Action", "Expected Output", "Actual Output" });
		try {
			driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		} catch (Exception e) {
			throw new IllegalStateException("Can't start web driver");
		}
	}

	@AfterClass
	public void afterClass() throws IOException {
		Set<String> keySet = testNGResults.keySet();
		int rownum = 0;
		for (String key : keySet) {
			Row row = sheet.createRow(rownum++);
			Object[] objArr = testNGResults.get(key);
			int cellnum = 0;
			for (Object obj : objArr) {
				Cell cell = row.createCell(cellnum++);
				if (obj instanceof Date)
					cell.setCellValue((double) obj);
				else if (obj instanceof Boolean)
					cell.setCellValue((double) obj);
				else if (obj instanceof String)
					cell.setCellValue((String) obj);
				else if (obj instanceof Double)
					cell.setCellValue((Double) obj);
			}
		}
		try {
			FileOutputStream out = new FileOutputStream(new File("SaveTestNG.xls"));
			workbook.write(out);
			out.close();
			System.out.println("sussessfull saved");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		 // Tạo thư mục cho ảnh chụp
	    File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);  
	    String screenshotDir = "./screenshots/";
	    File directory = new File(screenshotDir);
	    if (!directory.exists()){
	        directory.mkdir();
	    }

	    // Lưu ảnh với tên động dựa trên thời gian
	    SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd_HHmmss");
	    Date date = new Date();
	    String screenshotName = "screenshot_" + formatter.format(date) + ".png";
	    FileUtils.copyFile(scrFile, new File(screenshotDir + screenshotName));
//		driver.close();
//		driver.quit();
	}

}
