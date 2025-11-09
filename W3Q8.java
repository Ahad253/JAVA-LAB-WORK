import java.util.Scanner;
public class optional3 {
    public static void main (String[] args){
     Scanner input = new Scanner(System.in);
        System.out.print("Enter temperature in Celsius: ");
        float celsius = input.nextFloat();
        float fahrenheit = (celsius * 9/5) + 32;
        System.out.printf("Temperature in Fahrenheit = %.2fF\n", fahrenheit);
}
}
