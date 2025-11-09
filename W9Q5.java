/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q5 {
    public static abstract class Account{
        String ID;
        String name;
        String address;
        Account(String ID, String name, String address){
            this.ID=ID;
            this.name=name;
            this.address=address;
        }
        abstract void deposit();
        abstract void withdraw();
        
    }
        public static class Saving extends Account{
        double Min_Balance;
        Saving(String ID,String name,String address,double Min_Balance){
            super(ID,name,address);
            this.Min_Balance=Min_Balance;
        }
        void deposit(){
            System.out.println("Amount deposited in Saving account....");
        }
        void withdraw (){
            System.out.println("Withdrawl successful in Saving account... ");
        }
        void display(){
            System.out.println("----Saving Account-----");
            System.out.println("Name : "+name);
            System.out.println("Account number : "+ID);
            System.out.println("Address : "+address);
            System.out.println("Minimum balance : "+Min_Balance);
        }
    }
        public static class Current extends Account {
            double max_withdrawl_limit;
            Current(String ID,String name,String address,double max_withdrawl_limit){
            super(ID,name,address);
            this.max_withdrawl_limit=max_withdrawl_limit;
        }
            void deposit(){
                System.out.println("Amount deposited in Current account....");
            }
            void withdraw(){
                System.out.println("Withdrawl successful in Saving account... ");
            }
            void display(){
            System.out.println("----Current Account -----");
            System.out.println("Name : "+name);
            System.out.println("Account number : "+ID);
            System.out.println("Address : "+address);
            System.out.println("Max withdrawl limit : "+max_withdrawl_limit);
            }
        }
    public static void main(String[] args) {
        Saving s1 = new Saving("4566743","AHAD","ABC",5000);
        s1.display();
        Current c1 = new Current ("32456743","XYZ","DELHI",100000);
        c1.display();
    }
}

