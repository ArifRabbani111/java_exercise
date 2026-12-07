public class PP02_SeriesOdd {
    public static void main(String[] args) {
        System.out.print("For loop:    ");
        for (int i = 1; i <= 19; i += 2) System.out.print(i + " ");
        System.out.println();

        System.out.print("While loop:  ");
        int i = 1;
        while (i <= 19) { System.out.print(i + " "); i += 2; }
        System.out.println();

        System.out.print("Do-while:    ");
        int j = 1;
        do { System.out.print(j + " "); j += 2; } while (j <= 19);
        System.out.println();
    }
}