package week5;
import java.util.Scanner;
public class problem4 {
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a number up to which the sum has to be calculated:");
        int n=sc.nextInt();
        float sum=0;
        for(float i=1;i<=n;i++){
            sum=sum+1/i;
        }
        System.out.printf("Sum = %.2f\n",sum);
    
}
    
}
