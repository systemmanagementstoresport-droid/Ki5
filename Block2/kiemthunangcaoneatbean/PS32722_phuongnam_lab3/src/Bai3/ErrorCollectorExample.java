/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai3;

import org.junit.Assert;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ErrorCollector;

/**
 *
 * @author ADMIN
 */
public class ErrorCollectorExample {
    @Rule
public ErrorCollector collector = new ErrorCollector();
@Test
public void example() {
    collector.addError(new Throwable("There is an error in first line"));
    collector.addError(new Throwable("There is an error in second line"));
    System.out.println("Hello");
    try {
        Assert.assertTrue("A" == "B");
    } catch (Throwable t) {
    collector.addError(t);
    }
    System.out.println("World!!!!");
    }
}
