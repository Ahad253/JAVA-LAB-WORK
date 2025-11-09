/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ansar
 */
public class Q3 {
    public static void main(String[] args){
        int a[]={1,2,3,4,5};
        int len=a.length;
        int temp=a[0];
        a[0]=a[len-1];
        a[len-1]=temp;
        for(int e:a){
            System.out.print(e+",");
        }
        System.out.println("");
    }
    
}
