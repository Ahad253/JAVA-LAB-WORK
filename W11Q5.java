/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
public class Q5 {
    interface Device{
        void powerOn();
    }
    interface SmartDevice extends Device{
        void powerOn();
        void connectWifi();
    }
    static class SmartPhone implements SmartDevice{
        public void powerOn(){
            System.out.println("Turning ON...");
        }
        public void connectWifi(){
            System.out.println("Wifi connected successfully...");
        }
    }
    public static void main(String[] args) {
        SmartPhone S = new SmartPhone();
        S.powerOn();
        S.connectWifi();
    }
}
