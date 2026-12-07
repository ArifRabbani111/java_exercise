import java.util.Scanner;

public class PP01_GradeCalculator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter marks (0-100): ");
        int marks = scan.nextInt();
        String grade;
        if (marks >= 90) grade = "A+";
        else if (marks >= 80) grade = "A";
        else if (marks >= 70) grade = "A-";
        else if (marks >= 60) grade = "B";
        else if (marks >= 40) grade = "C+";
        else grade = "F";
        System.out.println("Grade: " + grade);
        scan.close();
    }
}