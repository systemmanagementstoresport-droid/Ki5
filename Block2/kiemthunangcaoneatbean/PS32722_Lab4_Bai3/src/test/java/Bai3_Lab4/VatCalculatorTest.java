/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package Bai3_Lab4;

import org.testng.annotations.Test;
import org.testng.Assert;

/**
 *
 * @author ADMIN
 */
public class VatCalculatorTest {
    @Test
        public void TestGetVatOnAmount(){
            VatCalculator calc = new VatCalculator();
            double excepted = 10;
            Assert.assertEquals(calc.GetvaiOnAmount(100), excepted);
             Assert.assertNotEquals(calc.GetvaiOnAmount(120), excepted);
        }
    
}
