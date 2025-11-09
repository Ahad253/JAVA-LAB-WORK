/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week5;
import java.util.Scanner;
public class PROBLEM3 {
    public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of rows:");
    int n=sc.nextInt();
    for(int i=1;i<=n;i++){
        for(int k=i;k<n;k++){
            System.out.print(" ");
        }
        for(int j=1;j<=i;j++){
    System.out.print(j);
  
        }
        System.out.println(" ");
        
    }
    }
    
}
