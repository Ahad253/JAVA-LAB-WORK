/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q4 {
    class InvalidAgeException extends Exception{
        public InvalidAgeException (){   
        }
    }
    void checkAge(int age) throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException();
        }
        else{
            System.out.println("Age is above 18....");
        }
    }
    public static void main(String[] args) {
        Q4 obj = new Q4();
        int age =7;
        try {
            obj.checkAge(age);
        }
        catch(InvalidAgeException e){
            System.out.println("Age is below 18...");
        }
        System.out.println("continue...");
    }
}
