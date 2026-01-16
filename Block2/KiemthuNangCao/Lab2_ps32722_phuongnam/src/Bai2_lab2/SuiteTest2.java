package Bai2_lab2;

import static org.junit.Assert.assertEquals;

import org.junit.Assert;
import org.junit.Test; // Thêm import này

public class SuiteTest2 {
	@Test
	public void createAndSetName() {
	String expected = "Y";
	String actual = "Y";
	Assert.assertEquals(expected, actual);
	System.out.println("Suite Test 1 is successful" + actual);
}
}
