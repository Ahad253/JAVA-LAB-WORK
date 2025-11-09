/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q7 {
    static class Employee {
        String empName;
        int empId;
        class Salary {
            double basic, hra, pf;
            Salary(double basic, double hra, double pf) {
                this.basic = basic;
                this.hra = hra;
                this.pf = pf;
            }
            void displaySalary() {
                System.out.println("Basic: " + basic);
                System.out.println("HRA: " + hra);
                System.out.println("PF: " + pf);
            }
        }
        class JoiningDate {
            int day, month, year;
            JoiningDate(int day, int month, int year) {
                this.day = day;
                this.month = month;
                this.year = year;
            }
            void displayJoiningDate() {
                System.out.println("Joining Date: " + day + "/" + month + "/" + year);
            }
        }
        void displayEmployee(Salary s, JoiningDate j) {
            System.out.println("Employee Name: " + empName);
            System.out.println("Employee ID: " + empId);
            s.displaySalary();
            j.displayJoiningDate();
        }
    }
    public static void main(String[] args) {
        Employee emp =new Employee();
        emp.empName = "ABC";
        emp.empId = 101;
        Employee.Salary sal = emp.new Salary(30000, 5000, 2000);
        Employee.JoiningDate join = emp.new JoiningDate(15, 6, 2022);
        emp.displayEmployee(sal, join);   
    }
}
