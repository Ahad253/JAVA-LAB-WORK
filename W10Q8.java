/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q8 {
    static class Shape {
        void area(int side) {
            int result = side * side;
            System.out.println("Area of Square: " + result);
        }
        void area(int length, int breadth) {
            int result = length * breadth;
            System.out.println("Area of Rectangle: " + result);
        }
        void area(double radius) {
            double result = 3.14159 * radius * radius;
            System.out.printf("Area of Circle : %.2f\n",result);
        }
    }
    public static void main(String[] args) {
        Shape s = new Shape();
        s.area(5);       
        s.area(4, 7);       
        s.area(3.5);         
    }
}

