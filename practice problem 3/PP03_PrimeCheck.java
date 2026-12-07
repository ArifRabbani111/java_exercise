import java.util.Scanner;

public class PP03_PrimeCheck {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = scan.nextInt();
        boolean prime = (n > 1);
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) { prime = false; break; }
        }
        if (prime) System.out.println(n + " is PRIME.");
        else System.out.println(n + " is NOT prime.");
        scan.close();
    }
}