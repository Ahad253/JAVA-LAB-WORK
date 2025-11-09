import java.util.Scanner;
public class optional1 {
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers a and b:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int temp=0;
        temp=a;
        a=b;
        b=temp;
        System.out.println("Values after swapping are a= "+a+" b= "+b);
        
    }
    
}
