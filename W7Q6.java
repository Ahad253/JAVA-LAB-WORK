/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
import java.util.Scanner;
public class Q6 {
    public static int fibR(int n){
        if(n==0)
            return 0;
        else if(n==1)
            return 1;
        else 
            return fibR(n-1)+fibR(n-2);
    }
    public static void fib(int n){
        int a=0,b=1;
        for(int i=0;i<n;i++){
            System.out.print(a+" ");
            int nextTerm=a+b;
            a=b;
            b=nextTerm;    
        }
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner (System.in);
        System.out.print("Enter number of elements: ");
        int n=sc.nextInt();
        System.out.print("Fibonacci series using recurrsion: ");
        for(int i=0;i<n;i++){
        System.out.print(fibR(i)+" ");   
        }
        System.out.println("");
        System.out.print("Fibonacci series without recurrsion: ");
        fib(n);
        System.out.println("");
    }

}
