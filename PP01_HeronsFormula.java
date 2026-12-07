import java.util.Scanner;

public class PP01_HeronsFormula {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter side a: ");
        double a = scan.nextDouble();
        System.out.print("Enter side b: ");
        double b = scan.nextDouble();
        System.out.print("Enter side c: ");
        double c = scan.nextDouble();
        double s = (a + b + c) / 2;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        System.out.println("Area of triangle: " + area);
        scan.close();
    }
}