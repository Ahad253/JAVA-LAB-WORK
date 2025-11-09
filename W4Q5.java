
package week.pkg4;
import java.util.Scanner;
public class problem5 {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter an number:");
        float n=sc.nextFloat();
    
        while(n>10){
            n=n/2;
            System.out.println(n);
        }
    }
    
}
