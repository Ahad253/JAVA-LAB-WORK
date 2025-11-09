import java.util.Scanner;
public class problem4 {
    public static void main(String[] args){
        Scanner input=new Scanner (System.in);
        System.out.println("Enter three numbers:");
        float a=input.nextInt();
        float b=input.nextInt();
        float c=input.nextInt();
        float avg=(a+b+c)/3;
        System.out.printf("Average=%.2f\n",avg );
        
    }
    
}
