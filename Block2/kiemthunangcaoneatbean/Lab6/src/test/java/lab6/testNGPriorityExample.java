/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package lab6;

import static org.testng.Assert.*;
import org.testng.annotations.Test;

/**
 *
 * @author ADMIN
 */
public class testNGPriorityExample {
@Test
public void registerAccount()
{
System.out.println("First register your account");
}
@Test(priority=2)
public void sendEmail()
{
System.out.println("Send email after login");
}
@Test(priority=1)
public void login()
{
System.out.println("Login to the account after registration");
}
}
