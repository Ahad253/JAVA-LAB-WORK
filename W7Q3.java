/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
import java.util.Scanner;
public class Q3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter string: ");
        String s1=sc.nextLine();
        System.out.println("Entered string: "+s1);
        char[] a = s1.toCharArray();
        int len=a.length;
        for(int i=0;i<len/2;i++){ 
            char temp=a[i];
            a[i]=a[len-i-1];
            a[len-i-1]=temp;
        }
        s1=new String(a);
        System.out.println("Reversed string: "+s1);
        }
    }


