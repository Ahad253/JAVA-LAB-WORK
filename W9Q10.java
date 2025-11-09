/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q10 {
    public static class Student{
        int rollNo;
        String name;
        int marks;
        static String schoolName;
        void display(){
            System.out.println("-----Student details-----");
            System.out.println("Name : "+name);
            System.out.println("rollNo : "+rollNo);
            System.out.println("marks : "+marks);
            System.out.println("School : "+schoolName);
        }
        static String changeSchoolName(String newName){
            schoolName=newName;
            return schoolName;
        }
        
    }
    public static void main(String[] args) {
        Student s = new Student();
        s.marks=100;
        s.name="Ahad";
        s.rollNo=547;
        s.schoolName="STS School";
        s.display();
        Student.changeSchoolName("SHSS School");
        s.display();
    }
}
