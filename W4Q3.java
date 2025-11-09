

package week.pkg4;
import java.util.Scanner;
public class problem3 {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter an integer to print it's table:");
        int n=0;
        n=sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(n+" X "+i+" = "+n*i);
        }
    }
    
}
