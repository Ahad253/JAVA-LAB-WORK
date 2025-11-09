/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q3 {
    interface Bike {
        void offers();
        default void details(){
            System.out.println("Top speed is 150+..");    
        }
    }
    interface Scooty{
        void offers();
        default void details(){
            System.out.println("Top speed is below 100..");
        }
    }
    class BuySomething implements Bike,Scooty{
        public void offers(){
            System.out.println("10% discount on electric scooties..");
            System.out.println("5% discount on bikes..");
        }
        public void details(){
            Bike.super.details();
            Scooty.super.details();
        }
    }
    public static void main(String[] args) {
        Q3 obj = new Q3();
        BuySomething s = obj.new BuySomething();
        s.offers();
        s.details();
    }
}
