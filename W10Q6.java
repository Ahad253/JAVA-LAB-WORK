/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q6 {
    static class University {
        String name;
        int ranking;
    }
    static class Faculty extends University {
        String name; 
        void Details() {
            System.out.println("Faculty Name: " + name);
        }
    }
    static class Department extends Faculty {
        String name; 
        String chairman;
        void Details() {
            System.out.println("Department Name: " + name);
            System.out.println("Chairman: " + chairman);
        }
        void Display() {
            super.Details();  
            Details();   
        }
    }
    public static void main(String[] args) {
        Department dept = new Department();
        dept.ranking = 2;  
        ((Faculty)dept).name = "Faculty of Science"; 
        dept.name = "Computer Science";   
        dept.chairman = "Dr. A.R.F";      
        dept.Display();
        System.out.println("University Ranking: " + dept.ranking);
    }
}
