/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q1{
    interface Account{
        void deposit();
        void withdraw();
        static void aboutbank(){
            System.out.println("Private Bank...");
        }    
    }
    class Saving implements Account{
        public void deposit(){
            System.out.println("Amount deposited in saving account...");
        }
        public void withdraw(){
            System.out.println("Amount withdrawal successfully from saving account.");
        }
    }
    class Current implements Account{
       public void deposit(){
            System.out.println("Amount deposited in current account...");
        }
        public void withdraw(){
            System.out.println("Amount withdrawal successfully from current account.");
        }
    }
    public static void main(String[] args) {
        Q1 obj = new Q1();
        Account.aboutbank();
        Saving s = obj.new Saving();
        s.deposit();
        s.withdraw();
        Current c = obj.new Current ();
        c.deposit();
        c.withdraw();
    }    
}
