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
    class InsufficientFundsException extends Exception {
        public InsufficientFundsException() {
        }
    }
    void checkBalance(int amountWithdraw) throws InsufficientFundsException {
        int balance = 5000; 
        if (amountWithdraw > balance) {
            throw new InsufficientFundsException();
        } else {
            balance -= amountWithdraw;
            System.out.println("Withdrawal successful! Current balance = " + balance);
        }
    }
    public static void main(String[] args) {
        Q3 obj = new Q3();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount to withdraw: ");
        int amount = sc.nextInt();
        try {
            obj.checkBalance(amount);
        } 
        catch (InsufficientFundsException e) {
            System.out.println("Transaction failed ! insufficient balance");
        }
        System.out.println("continue...");
    }
}
