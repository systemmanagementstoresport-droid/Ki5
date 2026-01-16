package Bai1.Lab71;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class testclass1 {
	@Test(groups="myGroup")
	public void t1() {
	Assert.assertTrue(false);
	}
	
	@Test(groups="myGroup")
	public void t2() {
	Assert.assertTrue(false);
	}
	
	@Test(groups="myGroup")
	public void t3() {
	}
	
	@Test
	public void t4() {
	}
	
	@Test(dataProvider="dp")
	public void t5(String param) {
	}
	
	@DataProvider
	private Object[][] dp() {
	
	return new Object[][]{{"one"}, {"two"}};
}
}
