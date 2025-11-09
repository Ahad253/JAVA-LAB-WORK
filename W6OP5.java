/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ansar
 */
import java.util.Scanner;
public class OP5 {
    public static void main(String[] args){
 
        Scanner sc= new Scanner(System.in);
        String s1="ABDUL AHAD";
        int count=0;
        System.out.print("Enter a character:");
        char x=sc.nextLine().charAt(0);
        int len=s1.length();
        for(int i=0;i<len;i++){
        if(x==s1.charAt(i)){
            count++;
        } 
        }
        if(count==0)
            System.out.println("Not found!");
        else
        System.out.println("frequency="+count);
    
    }
    
}
