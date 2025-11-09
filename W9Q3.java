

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
    public static class Account{
        String name;
        String id;
        String address;
        void withdraw(){
           System.out.println("withdrawl Successful.....");
       }
        void deposit(){
            System.out.println("Amount deposited....");
        }
        static void SI(double p,double r,double t){
            System.out.println("Simple interest : "+(p*r*t)/100); 
        }
        static void CI(double p, double r, double t){
            double amount =p*Math.pow(1+r/100, t);
            System.out.println("Compound interest : "+(amount-p));
        }
    }
    public static void main(String[] args) {
        Account A1 = new Account();
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter principal, rate and time(in years) : ");
        double p=sc.nextDouble();
        double r=sc.nextDouble();
        double t=sc.nextDouble();
        A1.SI(p,r,t);
        A1.CI(p,r,t);
   }
}
    