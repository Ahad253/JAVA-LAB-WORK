/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
import java.util.Scanner;
abstract class Account {
    protected int id;
    protected String account_holder_name;
    protected String address;
    protected double balance;
    Account(int id, String account_holder_name, String address, double balance) {
        this.id = id;
        this.account_holder_name = account_holder_name;
        this.address = address;
        this.balance = balance;
    }
    abstract void deposit(double amount);
    abstract void withdraw(double amount);
    public void display() {
        System.out.println("----------- Account Details -----------");
        System.out.println("Account ID: " + id);
        System.out.println("Holder Name: " + account_holder_name);
        System.out.println("Address: " + address);
        System.out.println("Balance: " + balance);
    }
}
class SavingsAccount extends Account {
    SavingsAccount(int id, String name, String address, double balance) {
        super(id, name, address, balance);
    }
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Invalid or insufficient balance!");
        }
    }
}
public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Address: ");
        String address = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();
        SavingsAccount acc = new SavingsAccount(id, name, address, balance);
        System.out.print("Enter deposit amount: ");
        double dep = sc.nextDouble();
        acc.deposit(dep);
        System.out.print("Enter withdraw amount: ");
        double wd = sc.nextDouble();
        acc.withdraw(wd);
        acc.display();
    }
}
