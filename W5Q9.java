/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week5;
import java.util.Scanner;
public class optional3 {
    public static void main(String[] args){
        System.out.print("Enter a word:");
        Scanner sc =new Scanner(System.in);
           String s=sc.nextLine();
           int len=s.length();
           for(int i=0;i<len/2;i++){
               if(s.charAt(i)!=s.charAt(len-i-1)){
                   System.out.println(s+" is not a palindrome");
                   break;
                   
               }
           }
               System.out.println(s+" is a palindrome");
           
    }
    
}

    

