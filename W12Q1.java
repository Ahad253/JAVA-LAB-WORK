/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
import java.util.Scanner;
public class Q1 {
    static int methodWithException(int a,int b){
        return a/b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter two integers : ");
        int a = sc.nextInt();
        int b= sc.nextInt();
      
        try{
            int c = methodWithException(a,b);
            for(int i=1;i<5;i++){
                System.out.println(c);
                break;
            }
        }
        catch (ArithmeticException e){
            System.out.println("Divisor should not be zero");
        }
        
    }
}
