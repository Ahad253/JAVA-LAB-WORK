/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week5;
import java.util.Scanner;

public class optional4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int n = sc.nextInt();
        String rev = "";
        if (n == 0) {
            rev = "0";
        } else {
            while(n > 0){
                int r = n % 16;
                n = n / 16;
                if(r == 10)
                    rev = 'A' + rev;
                else if(r == 11)
                    rev = 'B' + rev;
                else if(r == 12)
                    rev = 'C' + rev;
                else if(r == 13)
                    rev = 'D' + rev;
                else if(r == 14)
                    rev = 'E' + rev;
                else if(r == 15)
                    rev = 'F' + rev;
                else
                    rev = r + rev;
            }
        }
        System.out.println("Hexadecimal = " + rev);
        System.out.print("Enter a hexadecimal number: ");
        String hex = sc.next().toUpperCase();
        int decimal = 0;
        int power = 1; 
        for (int i = hex.length() - 1; i >= 0; i--) {
            char ch = hex.charAt(i);
            int value;
            if (ch >= '0' && ch <= '9')
                value = ch - '0';
            else if (ch >= 'A' && ch <= 'F')
                value = ch - 'A' + 10;
            else {
                System.out.println("Invalid hexadecimal digit: " + ch);
                return;
            }
            decimal += value * power;
            power *= 16;
        }
        System.out.println("Decimal = " + decimal);
    }
}
