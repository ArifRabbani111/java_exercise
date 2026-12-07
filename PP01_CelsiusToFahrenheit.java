import java.util.Scanner;

public class PP01_CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter Celsius: ");
        double c = scan.nextDouble();
        double f = (c * 9.0 / 5.0) + 32;
        System.out.println("Fahrenheit: " + f);
        scan.close();
    }
}