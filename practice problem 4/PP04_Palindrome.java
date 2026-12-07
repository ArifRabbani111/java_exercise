import java.util.Scanner;

public class PP04_Palindrome {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = scan.nextLine();
        String rev = new StringBuilder(s).reverse().toString();
        if (s.equalsIgnoreCase(rev)) System.out.println("Palindrome!");
        else System.out.println("Not a palindrome.");
        scan.close();
    }
}