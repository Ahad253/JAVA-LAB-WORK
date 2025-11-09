/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ansar
 */
public class OP1 {
    public static void main(String[] args){
    
        System.out.println("Prime numbers between 0 and 100:");
        for(int i=2;i<100;i++){
            boolean isprime=true;
            for(int j=2;j<Math.sqrt(i);j++){
            if(i%j==0){
                isprime=false;
                break;
            }
            }
            if(isprime)
                System.out.print(i+",");
            }
        System.out.println("");
            }
        }

