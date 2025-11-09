/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
class Employee {
    protected String name;
    protected double salary;
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    public void showDetails() {
        System.out.println("----- Employee Details -----");
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}
class Manager extends Employee {
    private String department;
    Manager(String name, double salary, String department) {
        super(name, salary);
        this.department = department;
    }
    @Override
    public void showDetails() {
        System.out.println("----- Manager Details -----");
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
    }
}
public class Q7 {
    public static void main(String[] args) {
        Manager m1 = new Manager("Ahad", 85000, "IT");
        m1.showDetails();
    }
}
