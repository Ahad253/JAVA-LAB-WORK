/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ansar
 */
import java.util.Scanner;
public class Q6 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a[]={0,1,2,3,4,5};
            System.out.print("Enter a number to search:");
            int n=sc.nextInt();
            boolean isfound=true;
        for(int i=0;i<a.length;i++){
            if(a[i]==n){
                System.out.println("Number is found at index "+i);
                isfound=true;
                break;
            }  
            else{
                isfound=false;
            }
        }
        if(isfound==false)
            System.out.println("Not found!");
        
    }
    
}
