/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Abdul Ahad
 */
import java.io.IOException;
import java.io.FileReader;
public class Q2 {
    static void function3() throws IOException{
        FileReader f = new FileReader ("abc.txt");
    }
    static void function1() {
        try{
            function3();
        }
        catch(IOException e){
            System.out.println("File doesnot exist");
        }
    }
    void function2 () throws IOException{
        function3();
    }
    public static void main(String[] args) {
        function1();
        System.out.println("continue....");
    }
}
