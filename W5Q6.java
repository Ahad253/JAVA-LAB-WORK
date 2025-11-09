/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week5;

import java.util.Scanner;
public class PROBLEM6 {
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter an integer to find it's factorial:");
        int n=sc.nextInt();
        int fact=1;
        
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        System.out.println(n+"! = "+fact);
    }
    
}
