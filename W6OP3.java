/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ansar
 */
import java.util.Scanner;
public class OP3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms:");
        int n=sc.nextInt();
        int a=0,b=1;
        for(int i=1;i<=n;i++){
            System.out.print(a+",");
            int nextTerm=a+b;
            a=b;
            b=nextTerm;
        }
        System.out.println("");
        
    }
    
}
