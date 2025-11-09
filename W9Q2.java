/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q2 {
    public static class University{
        String Uniname;
        int ranking;
    void printrank(){
        System.out.println("University ranking : "+ranking);
    }
    }
    public static class Faculty extends University{
        String Facname;
        void details(){
            System.out.println("Faculty : "+Facname);
        }
    }
    public static class Department extends Faculty{
        String Depname;
        String chairman;
        void details(){
            System.out.println("Department : "+Depname);
            System.out.println("Chariman : "+chairman);
        }
        void display(){
            printrank();
            super.details();
            details();
           
        }
    }
    public static void main(String[] args) {
    Department D = new Department();
    D.ranking=10;
    D.Depname="COMPUTER SCIENCE";
    D.Facname="Faculty of Science";
    D.chairman="Prof. Arman Rasool Faridi";
   
    D.display();
    
    }
}
