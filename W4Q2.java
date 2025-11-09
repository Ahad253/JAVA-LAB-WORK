
package week.pkg4;
import java.util.Scanner;
public class problem2 {
    public static void main (String[] args){
        int a,b,c;
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter three numbers:");
        a=sc.nextInt();
        b=sc.nextInt();
        c=sc.nextInt();
        if(a>b&&a>c){
            System.out.println(a+" is biggest");
        }
        if(b>a&&b>c){
            System.out.println(b+" is biggest");
        }
        if(c>a&&c>b){
            System.out.println(c+" is biggest");
        }
    }
}