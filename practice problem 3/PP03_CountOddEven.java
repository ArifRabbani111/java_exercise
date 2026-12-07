public class PP03_CountOddEven {
    public static void main(String[] args) {
        int[] arr = {3, 8, 15, 22, 7, 10, 41, 56};
        int even = 0, odd = 0;
        for (int v : arr) {
            if (v % 2 == 0) even++; else odd++;
        }
        System.out.println("Even count: " + even);
        System.out.println("Odd count: " + odd);
    }
}