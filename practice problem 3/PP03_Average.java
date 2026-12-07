public class PP03_Average {
    public static void main(String[] args) {
        double[] values = {10.5, 20, 30.75, 40, 55.25};
        double sum = 0;
        for (double v : values) sum += v;
        double avg = sum / values.length;
        System.out.println("Average: " + avg);
    }
}