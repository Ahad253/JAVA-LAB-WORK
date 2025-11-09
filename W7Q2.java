/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
import java.util.Scanner;
public class Q2 {
    public static void sort(int a[]){
        for(int i=0;i<a.length;i++){
            for(int j=i;j<a.length;j++){
                if(a[i]>a[j]){
                int temp=a[i];
                a[i]=a[j];
                a[j]=temp;
                }
            }
        }
        for(int e:a){
            System.out.print(e+" ");
        }
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.print("Enter number of elements: ");
        int n=sc.nextInt();
        int x[]=new int [n];
        for(int i=0;i<n;i++){
            System.out.print("Enter element a["+i+"]");
            x[i]=sc.nextInt();
        }
        System.out.print("Entered array: ");
        for(int e:x){
            System.out.print(e+" ");
        }
        System.out.println("");
        sort(x);
    }

}
