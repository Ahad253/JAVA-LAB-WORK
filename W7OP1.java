/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
import java.util.Scanner;
public class OP1 {
    public static int gcdR(int a,int b){
        if(a%b==0)
            return b;
        else 
            return gcd(b,a%b);
    }
    public static int gcd(int a,int b){
        while(b>0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter two numbers: ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Gcd using recurrsion = "+gcdR(a,b));
        System.out.println("Gcd without using recurrsion = "+gcd(a,b));
    }

}
