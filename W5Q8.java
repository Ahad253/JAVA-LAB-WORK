package week5;

import java.util.Scanner;
public class optional2 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
           System.out.print("Enter the number:");
            int n=sc.nextInt();
            while(n!=0){
                int lsd=n%10;
                System.out.print(lsd);
                n=n/10;
            }        
            System.out.println(""); 
    }
    
}

    

