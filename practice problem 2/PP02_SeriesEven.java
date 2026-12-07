public class PP02_SeriesEven {
    public static void main(String[] args) {
        System.out.print("For loop:    ");
        for (int i = 2; i <= 20; i += 2) System.out.print(i + " ");
        System.out.println();

        System.out.print("While loop:  ");
        int i = 2;
        while (i <= 20) { System.out.print(i + " "); i += 2; }
        System.out.println();

        System.out.print("Do-while:    ");
        int j = 2;
        do { System.out.print(j + " "); j += 2; } while (j <= 20);
        System.out.println();
    }
}