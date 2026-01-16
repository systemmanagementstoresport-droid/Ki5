package Bai1.Lab71;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class testclass {
	@Test
	public void a1() {
	}
	@Parameters("param")
	@Test
	public void a2(String param) {
	}
	@Test(enabled=false)
	public void a3() {
	}
}
