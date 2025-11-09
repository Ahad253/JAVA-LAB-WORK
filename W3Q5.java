import java.util.Scanner;
public class problem5 {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("Enter the position of 1 point:");
        float a=input.nextFloat();
        System.out.println("Enter the position of 2 point:");
        float b=input.nextFloat();
        float difference=Math.abs(a-b);
        System.out.printf("Distance between 2 points is :%.2f\n",difference);
        
    }
    
}
