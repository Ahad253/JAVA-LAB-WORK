/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
class CAR {
    private String model;
    private String color;
    private int price;
    public CAR() {
        this("Unknown", "Not set"); 
    }
    public CAR(String model) {
        this(model, "Not set"); 
    }
    public CAR(String model, String color) {
        this.model = model;
        this.color = color;
        this.price = 0; 
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }

    public int getPrice() {
        return price;
    }
    public void setDetails(String model, String color, int price) {
        setModel(model);
        setColor(color);
        setPrice(price);
    }
    public String getDetails() {
        return "Model: " + getModel() + ", Color: " + getColor() + ", Price: " + getPrice();
    }

    public void display() {
        System.out.println("Car Details:");
        System.out.println("Model: " + model);
        System.out.println("Color: " + color);
        System.out.println("Price: " + price);
        System.out.println("-------------------------");
    }
}

public class OPTIONAL {
    public static void main(String[] args) {
        CAR car1 = new CAR();
        car1.setPrice(500000); 
        car1.display();

        CAR car2 = new CAR("Toyota");
        car2.setPrice(1200000); 
        car2.display();

        CAR car3 = new CAR("Honda", "Red");
        car3.setPrice(1500000); 
        car3.display();
    }
}

