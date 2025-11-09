
package week.pkg4;
import java.util.Scanner;
public class optional2 {
    public static void main (String [] args){
        Scanner sc= new Scanner (System.in);
        System.out.print("Enter four integers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();  
        if(a<b&&a<c&&a<d)
            System.out.println(a+" is smallest");
        if(b<a&&b<c&&b<d)
            System.out.println(b+" is smallest");
        if(c<a&&c<b&&c<d)
            System.out.println(c+" is smallest");
        if(d<a&&d<b&&d<c)
            System.out.println(d+" is smallest");
    }
    
}
