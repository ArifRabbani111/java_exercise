import java.util.Scanner;

public class PP01_AreaCircle {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter radius: ");
        double radius = scan.nextDouble();
        double area = Math.PI * radius * radius;
        System.out.println("Area of circle: " + area);
        scan.close();
    }
}