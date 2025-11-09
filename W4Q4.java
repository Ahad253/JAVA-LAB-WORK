
package week.pkg4;
import java.util.Scanner;
public class problem4 {
    public static void main (String[] args){
        Scanner sc= new Scanner(System .in);
        System.out.println("Enter N to find sum of N natural numbers: ");
        int N=sc.nextInt();
        int sum=(N*(N+1))/2;
        System.out.println("SUM = "+sum);
    }
    
}
