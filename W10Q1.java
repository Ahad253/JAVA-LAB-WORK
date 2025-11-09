/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q1 {
    static class Person {
        String name;
        String phone;
        Person(String name, String phone){
            this.name=name;
            this.phone=phone;
        }
        class Address {
            String houseNo;
            String street;
            String city;
            String state;

            Address(String houseNo, String street, String city, String state) {
                this.houseNo = houseNo;
                this.street = street;
                this.city = city;
                this.state = state;
            }

            void displayAddress() {
                System.out.println("Address: " + houseNo + ", " + street + ", " + city + ", " + state);
            }
        }
        class DateOfBirth {
            String day;
            String month;
            String year;

            DateOfBirth(String day, String month, String year) {
                this.day = day;
                this.month = month;
                this.year = year;
            }

            void displayDob() {
                System.out.println("Date of Birth: " + day + "/" + month + "/" + year);
            }
        }
        void display(Address addr, DateOfBirth dob) {
            System.out.println("Name: " + name);
            System.out.println("Phone: " + phone);
            addr.displayAddress();
            dob.displayDob();
        }
    }
    public static void main(String[] args) {
        Person p = new Person("Abdul Ahad","7055533374");
        Person.Address addr = p.new Address("123", "Street no.5", "Aligarh", "U.P.");
        Person.DateOfBirth dob = p.new DateOfBirth("05", "jan", "2005");
        p.display(addr, dob);
    }
}
