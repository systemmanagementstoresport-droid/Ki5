package bai2;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import Bai2.person;
import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Rule;
import org.junit.rules.ExpectedException;

/**
 *
 * @author ADMIN
 */
public class PersonTest {
    
    /**- Sử dụng “ExpectedException Rule” trong lơp test để theo dõi ngoại lệ/
     * 
     */

//  @Rule
//  public ExpectedException exception = ExpectedException.none();
//  @Test
//  public void testExpectedException(){
//      exception.expect(IllegalArgumentException.class);
//      new person("Fpoly",-1);
//  }
    /**-Sử dụng “@Test annotation” trong lơp test để theo dõi ngoại lệ/
     * 
     */
//    @Test(expected = IllegalArgumentException.class)
//    public void testExpectedException2() {
//    new person("Fpoly", -1);
//}
    
    /***- Sử dụng khối “try-catch” trong lơp test để theo dõi ngoại lệ/
     * 
     */
    @Test
    public void testExpectedException3(){
    try {
    new person("Fpoly", -1);
    fail("Should have thrown an IllegalArgumentException because age is invalid!");
    } catch (IllegalArgumentException e) {
    }
    }
}

