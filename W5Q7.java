/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week5;

import java.util.Scanner;
public class optional1 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
           System.out.print("Enter the number of elements:");
            int n=sc.nextInt();
            int a[]=new int[n];
            int big=0;
            for(int i=0;i<n;i++){
                System.out.println("Enter element a["+i+"]");
                a[i]=sc.nextInt();
        }
            for(int j=0;j<n;j++){
                if(a[j]>big){
                    big=a[j];
                }
            }
            System.out.println(big+" is largest");
    }
    
}
