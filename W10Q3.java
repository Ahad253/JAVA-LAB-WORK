/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q3 {
    void minMaxAdd(int a, int b) {
        System.out.println("For integers : ");
        System.out.println("Minimum: " + Math.min(a, b));
        System.out.println("Maximum: " + Math.max(a, b));
        System.out.println("Addition: " + (a + b));
        System.out.println();
    }
    void minMaxAdd(double a, double b) {
        System.out.println("For real numbers : ");
        System.out.println("Minimum: " + Math.min(a, b));
        System.out.println("Maximum: " + Math.max(a, b));
        System.out.println("Addition: " + (a + b));
        System.out.println();
    }
    void minMaxAdd(String a, String b) {
        int result = a.compareTo(b);
        System.out.println("For Characters : ");
        if(result>0){
            System.out.println("Minimum : "+b);
            System.out.println("Maximum : "+a);
        }
        else{
            System.out.println("Minimum : "+a);
            System.out.println("Maximum : "+b);
        }
        System.out.println("Addition: " + (a + b));
        System.out.println();
    }
    public static void main(String[] args) {
        Q3 obj = new Q3 ();
        obj.minMaxAdd(10, 25);   
        obj.minMaxAdd(5.6, 3.2);    
        obj.minMaxAdd("A", "C");     
    }
}

