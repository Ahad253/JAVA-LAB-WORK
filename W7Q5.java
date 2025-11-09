/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
import java.util.Scanner;
public class Q5 {
public static int fact(int n){
    if(n==0||n==1)
        return 1;
    else
        return n*fact(n-1);
}

    public static void main(String[] args){
        Scanner sc= new Scanner (System.in);
        System.out.print("Enter a number: ");
        int n=sc.nextInt();
        System.out.println(n+"! = "+fact(n));
    }
}
