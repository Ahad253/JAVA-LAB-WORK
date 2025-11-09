/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ansar
 */
import java.util.Scanner;
public class Q2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter an integer:");
        int n=sc.nextInt();
        boolean isprime= true;
        for(int i=2;i<Math.sqrt(n);i++){
            if(n%i==0){
                isprime= false;
            System.out.println(n+" is not a prime number");
                break;
            }
                
        }
        if(isprime)
            System.out.println(n+" is a prime number");
        
    }
}
