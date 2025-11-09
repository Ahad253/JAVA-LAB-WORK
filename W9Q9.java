/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
import java.util.Scanner;
public class Q9 {
    public static class MathOperations{
        static int GCD(int a,int b){
            if(a%b==0)
                return b;
            else 
                return GCD(b,a%b);
        }
        static int LCM(int a, int b){
            return (a*b)/GCD(a,b);
        }
    }
    public static void main(String[] args) {
        int a,b;
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter two integers : ");
        a=sc.nextInt();
        b=sc.nextInt();
 
        System.out.println("GCD : "+MathOperations.GCD(a,b));
        System.out.println("LCM : "+MathOperations.LCM(a,b));
    }
}
