/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ansar
 */
public class OP2 {
    public static void main(String[] args){
        int a[]={2,3,6,8,6,7};
        int len=a.length;
        for(int i=0;i<len;i++){
            for(int j=i+1;j<len;j++){
                if(a[i]>a[j]){
                    int temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }
        }
        System.out.println("Second largest element is:"+a[len-2]);
     
    }
    
}
