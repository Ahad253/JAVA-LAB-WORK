/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q5 {
    static class ObjectOriented {
        void abstraction() {
            System.out.println("Abstraction hides implementation details and shows only essential features.");
        }
        void polymorphism() {
            System.out.println("Polymorphism allows one interface to be used for different data types or methods.");
        }
        void inheritance() {
            System.out.println("Inheritance allows a class to acquire properties and behavior from another class.");
        }
    }
    static class JavaLanguage extends ObjectOriented {
        void persistence() {
            System.out.println("Persistence means data remains available even after the program ends (e.g., using databases).");
        }
        void interfaces() {
            System.out.println("Interfaces in Java define abstract methods that must be implemented by classes.");
        }
    }
    static class CPP extends ObjectOriented {
        void templateMethod() {
            System.out.println("Templates in C++ allow writing generic programs that work with different data types.");
        }
        void friendFunction() {
            System.out.println("Friend functions in C++ can access private and protected members of a class.");
        }
    }
    public static void main(String[] args) {
        JavaLanguage java = new JavaLanguage();
        System.out.println("Java Language : ");
        java.abstraction();
        java.polymorphism();
        java.inheritance();
        java.persistence();
        java.interfaces();
        System.out.println();
        CPP cpp = new CPP();
        System.out.println("C++ Language : ");
        cpp.abstraction();
        cpp.polymorphism();
        cpp.inheritance();
        cpp.templateMethod();
        cpp.friendFunction();
    }
}
