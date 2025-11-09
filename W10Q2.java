/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q2{
public static class Edible {
    public static class Fruit {
        static void fruitDetails(){
        System.out.println("Fruit: Mango, Apple, Banana");
        }
        void fruitPackaging() {
        System.out.println("Fruits are packed in boxes.");
        }
    }
    public static class Vegetable {
        static void vegetableDetails(){
            System.out.println("Vegetables: Potato, Tomato, Carrot");
        }
        void vegetablePackaging(){
            System.out.println("Vegetables are packed in bags.");
        }
    }
}
    public static void main(String[] args){
        Edible.Fruit.fruitDetails(); 
        Edible.Fruit f = new Edible.Fruit(); 
        f.fruitPackaging();

        Edible.Vegetable.vegetableDetails();
        Edible.Vegetable v = new Edible.Vegetable(); 
        v.vegetablePackaging();
    }
}



