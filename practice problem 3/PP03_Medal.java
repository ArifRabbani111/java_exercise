import java.util.Scanner;

public class PP03_Medal {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter letter grade (CGPA): ");
        double grade = scan.nextDouble();
        System.out.print("Completed semester? (true/false): ");
        boolean done = scan.nextBoolean();

        if (grade >= 3.5) {
            if (done) System.out.println("You get a MEDAL!");
            else System.out.println("Complete the semester first.");
        } else {
            if (done) System.out.println("Semester completed, but grade below 3.5.");
            else System.out.println("No medal.");
        }
        scan.close();
    }
}