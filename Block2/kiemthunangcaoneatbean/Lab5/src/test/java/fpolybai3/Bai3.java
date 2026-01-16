package fpolybai3;

import org.testng.annotations.Test;

public class Bai3 {
	@Test(groups = "Regression")
	public void testCase1() {
		System.out.println("1");
	}
	
	@Test(groups = "Regression")
	public void testCase2() {
		System.out.println("2");
	}
	
	@Test(groups = "SmokeTest")
	public void testCase3() {
		System.out.println("3");
	}
	
	@Test(groups = "Regression")
	public void testCase4() {
		System.out.println("4");
	}
}
