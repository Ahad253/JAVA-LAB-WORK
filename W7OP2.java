/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
import java.util.Scanner;
public class OP2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter first string: ");
        String s1=sc.nextLine();
        System.out.print("Enter second string: ");
        String s2=sc.nextLine();
        int len1=s1.length();
        int len2=s2.length();
        boolean isAnagram=false;
        s1=s1.toUpperCase();
        s2=s2.toUpperCase();
        char x[]=s1.toCharArray();
        char y[]=s2.toCharArray();
        for(int i=0;i<len1;i++){
            for(int j=i;j<len1;j++){
                if(x[i]>x[j]){
                char temp=x[i];
                x[i]=x[j];
                x[j]=temp;
                }
            }
        }
        s1=new String(x);
        for(int i=0;i<len2;i++){
            for(int j=i;j<len2;j++){
                if(y[i]>y[j]){
                char temp=y[i];
                y[i]=y[j];
                y[j]=temp;
                }
            }
        }
            s2=new String(y);
        if(s1.equals(s2))
            isAnagram=true;
        if(isAnagram)
            System.out.println("Yes strings are anagrams");
        else
            System.out.println("No strings are not anagrams");
    }
}
