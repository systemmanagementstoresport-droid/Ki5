package Bai1_lab2;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.After;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;

public class MathFuncTest {
private MathFunc math;
@Before
public void init () {
	math  = new MathFunc();
	
}
@After

public void tearDown() {
	math = null;
}
@Test
public void calls() {//ktra so lan goi phuong thuc factorial
	assertEquals(0, math.getCalls());
	math.factorial(1);
	assertEquals(1, math.getCalls());
	math.factorial(1);
	assertEquals(2, math.getCalls());
}
@Test
public void factorial() {//ktra tinh dung dan 
	assertTrue(math.factorial (0) == 1);//ss kqua tra ve voi gia tri da biet
	assertTrue(math.factorial (1) == 1);
	assertTrue(math.factorial (5) == 120);
}
@Test 
	(expected = IllegalArgumentException.class)
	public void factorialNegative () {
	math.factorial(-1);
}
@Ignore//bi bo qua trong qtrinh kthu
@Test
	public void todo () {
	assertTrue (math.plus(1, 1) == 3);
	}
}

