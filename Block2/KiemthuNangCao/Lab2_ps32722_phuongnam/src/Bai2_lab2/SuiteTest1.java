package Bai2_lab2;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class SuiteTest1 {
    public String message = "Fpoly";

    JUnitMessage demo = new JUnitMessage(message);

    @Test
    public void testJUnitMessage() {
        assertEquals(message, demo.printMessage(message));
    }
    @Test
    public void testJunitHiMessage() {
    	message = "Hi"+message;
    	System.out.println("junit Hi Message is printting");
    	assertEquals(message, demo.printMessage(message));
    	System.out.println("suite test 2 is successful"+message);
    }
}
