import java.util.Scanner;

public class PP01_AreaTriangle {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter base: ");
        double base = scan.nextDouble();
        System.out.print("Enter height: ");
        double height = scan.nextDouble();
        double area = 0.5 * base * height;
        System.out.println("Area of triangle: " + area);
        scan.close();
    }
}