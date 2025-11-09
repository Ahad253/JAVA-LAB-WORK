/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q1 {
    public static class vehicle{
        int price;
        vehicle(int price){
            this.price=price;
        }
        void cost(){
            System.out.println("Cost of vehicle : "+price); 
        }
    }
    public static class bus extends vehicle{
        bus(int price){
            super(price);
        }
        void display(){
            System.out.println("This is a Bus ");
        }
        @Override
        void cost() {
            super.cost(); 
        }
    }
    public static class train extends vehicle{
        train(int price){
            super(price);
        }
        void display(){
            System.out.println("This is a train ");
        }

        @Override
        void cost() {
            super.cost();
        }
        
    }
    public static void main(String[] args) {
        bus b = new bus (500000);
        b.display();
        b.cost();
       
        train t = new train(5000000);
        t.display();
        t.cost();
        
    }

}
