/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q9 {
    static class Vehicle {
        void run() {
            System.out.println("The vehicle is running.");
        }
    }
    static class Bike extends Vehicle {
        void run() {
            System.out.println("The bike is running on two wheels.");
        }
    }
    static class Car extends Vehicle {
        void run() {
            System.out.println("The car is running on four wheels.");
        }
    }
    public static void main(String[] args) {
        Vehicle v= new Vehicle();
        v = new Bike();
        v.run();
        v = new Car();
        v.run();
    }
}

