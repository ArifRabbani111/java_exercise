import java.util.Scanner;

public class PP01_PositiveInteger {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scan.nextInt();
        if (n > 0) {
            System.out.println(n + " is a positive integer.");
        } else {
            System.out.println(n + " is NOT a positive integer.");
        }
        scan.close();
    }
}