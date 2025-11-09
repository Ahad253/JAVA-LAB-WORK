/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ansar
 */
import java.util.Scanner;
public class Q4 {
    public static int max(int a[]){
        int Max=Integer.MIN_VALUE;
        for(int i=0;i<a.length;i++){
            if(a[i]>Max){
                Max=a[i];
            }
        }
        return Max;
    }
     public static int min(int a[]){
        int Min=Integer.MAX_VALUE;
        for(int i=0;i<a.length;i++){
            if(a[i]<Min){
                Min=a[i];
            }
        }
        return Min;
    }
    
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        System.out.print("Enter number of elements:");
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter element a["+i+"]:");
            a[i]=sc.nextInt();
        }
        System.out.println("Maximum ="+max(a));
        System.out.println("Minimum ="+min(a));
        
    }
    
}
