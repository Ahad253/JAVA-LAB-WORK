/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q4 {
    interface Printer {
        void connect();
        default void details(){
            System.out.println("Printer is an output device...");
        }
    }
    interface Scanner{
        void connect();
        default void details(){
            System.out.println("Scanner is an input device...");
        }    
    }
    class MultiFunctionMachine implements Printer,Scanner{
        public void connect(){
            System.out.println("printer connected successfully... ");
            System.out.println("Scanner connected successfully...");
        }
        public void  details(){
            Printer.super.details();
            Scanner.super.details();
        }
    }
    public static void main(String[] args) {
        Q4 obj = new Q4();
        MultiFunctionMachine M =obj.new MultiFunctionMachine(); 
        M.connect();
        M.details();
    }
}
