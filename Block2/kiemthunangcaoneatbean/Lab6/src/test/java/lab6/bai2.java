/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package lab6;

import com.beust.jcommander.Parameter;
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

/**
 *
 * @author ADMIN
 */
public class bai2 {
    
    @BeforeTest
    public void beforeTest(){
        System.out.println("testClass: before test ");
    }
    @Test
    public void unitLevel1(){
        System.out.println("testClass: Unit level1 testing");
    }
    @BeforeMethod
    public void beforeMethod(){
        System.out.println("testClass: before method");
    }
    @BeforeMethod
    public static void staticBeforeMethod(){
        System.out.println("TestClass: static before method");
    }
    @BeforeMethod
    @Parameters({"param"}) 
    public void beforeMethodWithParam(@Optional("i  am method") String p){
        System.out.println("testClass: Before method with param " +p);
    }

    @AfterMethod
    public void afterMethod(){
        System.out.println("testClass: After Method");
    }
    @BeforeClass
    public void beforeClass(){
        System.out.println("testClass: Before Method");
    }
    @AfterClass
    public void afterClass(){
          System.out.println("testClass: After Class");
    }
    @AfterTest
    public void afterTest(){
         System.out.println("testClass: After test");
    }
}
