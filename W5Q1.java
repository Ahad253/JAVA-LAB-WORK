/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week5;
import java.util.Scanner;
public class PROBLEM1 {
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter number of elements:");
        int n=sc.nextInt();
        
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter element a["+i+"]:");
            a[i]=sc.nextInt();
        }
        for(int e:a){
            System.out.print(e+",");
        }
        
    }
    
}
