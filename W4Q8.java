
package week.pkg4;
import java.util.Scanner;
public class optional3 {
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N to find sum of first N even numbers:");
        int N=sc.nextInt();
        int sum=N*(N+1);
        System.out.println("Sum = "+sum);
    }
    
}
