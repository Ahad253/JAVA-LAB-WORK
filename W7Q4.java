/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
import java.util.Scanner;
public class Q4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter String: ");
        String s1=sc.nextLine();
        boolean isPalin=true;
        char a[]=s1.toCharArray();
        int len=a.length;
        for(int i=0;i<len/2;i++){
            if( a[i]!=a[len-i-1]){
                isPalin=false;
            }
        }
       if(isPalin==false)
            System.out.println("Not a palindrome");
       else
            System.out.println("Yes it is a palindrome");
           
    } 
        
 }


