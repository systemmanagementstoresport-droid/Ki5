package Lab1.bai3;

import junit.framework.TestCase;
import org.junit.Test;

public class AppTest extends TestCase {

public AppTest(String testName) {
	super(testName);
}

public void testApp() {
	assertTrue(true);
}
@Test
public void testIsEvenNymber2() {
	App demo1  = new App();
	boolean result  = demo1.isEventNumber(2);
	assertTrue(result);
	
}
@Test
public void testIsEvenNumber4() {
	App demo1 = new App();
	boolean result = demo1.isEventNumber(4);
	}
}