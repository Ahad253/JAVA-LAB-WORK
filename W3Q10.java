import java.util.Scanner;
public class optional5 {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter radius : ");
        float radius = input.nextFloat();
        float circumference = 2 * 3.14f* radius;
        System.out.printf("Circumference of circle = %.2f\n", circumference);
        
    }
}
