/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q6 {
    public static class Shape {
        void area (){
            System.out.println("Calculating area....");
        }
    }
    public static class Rectangle extends Shape {
        float l;
        float b;
        Rectangle(float l,float b){
            this.l=l;
            this.b=b;
        }
        void area (){
            float area=l*b;
            System.out.println("-----area of rectangle------");
            System.out.println("area = "+area);
        }
    }
    public static class Circle extends Shape {
        float rad;
        Circle(float rad){
            this.rad=rad;
        }
        void area(){
            double area = 3.14*rad*rad;
            System.out.println("------area of circle------");
            System.out.printf("area = %.2f\n",area);
        }
    }
    public static void main(String[] args) {
        Rectangle r = new Rectangle (20,30);
        r.area();
        Circle c =new Circle (7);
        c.area();
    }
}
