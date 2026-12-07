public class PP04_ProductFilter {
    public static void filterProducts(String category) {
        System.out.println("Searching products by category: " + category);
    }
    public static void filterProducts(double minPrice, double maxPrice) {
        System.out.println("Searching products in price range: $" + minPrice + " - $" + maxPrice);
    }
    public static void filterProducts(String category, double minPrice, double maxPrice) {
        System.out.println("Searching products in category: " + category +
                " between $" + minPrice + " - $" + maxPrice);
    }
    public static void filterProducts(String category, double minPrice, double maxPrice, String brand) {
        System.out.println("Searching products in category: " + category +
                ", brand: " + brand + ", price: $" + minPrice + " - $" + maxPrice);
    }

    public static void main(String[] args) {
        filterProducts("electronics");
        filterProducts(100, 500);
        filterProducts("fashion", 50, 200);
        filterProducts("electronics", 1000, 2000, "Apple");
    }
}