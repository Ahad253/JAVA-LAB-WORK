/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ansar
 */
public class op4 {
    public static void main(String[] args){
        int a[]={0,1,2,3,4,5};
        int len=a.length;
        for(int i=0;i<len/2;i++){
            int temp=a[i];
            a[i]=a[len-i-1];
            a[len-i-1]=temp;
        }
        for(int e:a){
            System.out.print(e+",");
        }
        System.out.println("");
    }
    
}
