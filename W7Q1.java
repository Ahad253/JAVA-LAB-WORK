/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
import java.util.Scanner;
public class Q1 {
     public static void sort(int a[]){
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
                if(a[i]<a[j]){
                int temp=a[i];
                a[i]=a[j];
                a[j]=temp;
                }
            }
        }
       
    }
    public static int binarysearch(int a[],int n){
        int len=a.length;
        int start=0,end=len-1;
        int mid=(start+end)/2;
        while(start<=end){
            mid=(start+end)/2;
            if(n==a[mid])
                return mid;
            else if(n>a[mid])
                start=mid+1;
            else 
                end=mid-1;
        }
        return -1;
    }    
            
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.print("Enter number of elements: ");
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter element a["+i+"]: ");
            a[i]=sc.nextInt();
        }
        System.out.print("Enter element to search: ");
        int x=sc.nextInt();
        int index=binarysearch(a,x);
        if(index==-1)
            System.out.println("Element not found!");
        else
            System.out.println("Element is found at index: "+index);
    }    
}        
    
        
    
