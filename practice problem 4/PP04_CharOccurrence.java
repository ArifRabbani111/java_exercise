import java.util.Scanner;

public class PP04_CharOccurrence {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = scan.nextLine();
        System.out.print("Enter character to count: ");
        char ch = scan.next().charAt(0);
        int count = 0;
        for (int i = 0; i < s.length(); i++) if (s.charAt(i) == ch) count++;
        System.out.println("'" + ch + "' occurs " + count + " times.");
        scan.close();
    }
}