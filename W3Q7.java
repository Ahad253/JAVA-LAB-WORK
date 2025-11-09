import java.util.Scanner;
public class optional2 {
    public static void main (String[] args){
         Scanner input = new Scanner(System.in);

        System.out.println("Enter length of rectangle: ");
        float length = input.nextFloat();

        System.out.println("Enter breadth of rectangle: ");
        float breadth = input.nextFloat();

        float area = length * breadth;

        System.out.printf("Area of rectangle = %.2f\n", area);

    }
    
}
