import java.util.Scanner;

public class PP01_AreaEquilateral {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter arm length: ");
        double arm = scan.nextDouble();
        double area = (Math.sqrt(3) / 4) * arm * arm;
        System.out.println("Area of equilateral triangle: " + area);
        scan.close();
    }
}