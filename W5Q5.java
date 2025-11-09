
package week5;
import java.util.Scanner;
public class PROBLEM5 {
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        System.out.print("Enter an integer:");
        int n=sc.nextInt();
        int sum=0;
        while(n!=0){
            int lsd=n%10;
            sum=sum+lsd;
             n=n/10;
        }
        System.out.println("Sum = "+sum);
        
    }
    
}
