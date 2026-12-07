import java.util.Scanner;

public class PP03_Bonus {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter sales % (0-100): ");
        double sales = scan.nextDouble();
        System.out.print("Enter attendance % (0-100): ");
        double att = scan.nextDouble();
        int bonus;
        if (sales >= 95 && att == 100) bonus = 60;
        else if (sales >= 95 && att >= 90) bonus = 40;
        else if (sales >= 80 && att == 100) bonus = 40;
        else if (sales >= 80 && att >= 90) bonus = 20;
        else bonus = 5;
        System.out.println("Bonus: " + bonus + "%");
        scan.close();
    }
}