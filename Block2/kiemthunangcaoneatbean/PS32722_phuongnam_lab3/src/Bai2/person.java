/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bai2;

/**
 *
 * @author ADMIN
 */
public class person {
        private final String name;
        private final int age;
        
    public person(String name, int age) {
        this.name = name;
        this.age = age;
        if (age <= 0) {
        throw new IllegalArgumentException("Invalid age:" + age); }
        }
    
}
