public class PP05_Book {
    private String title;
    private String author;

    
    public PP05_Book(String title) {
        this.title = title;
        this.author = null;
    }

    public PP05_Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void print() {
        System.out.println("Title: " + title + ", Author: " + (author == null ? "(unknown)" : author));
    }

    public static void main(String[] args) {
        PP05_Book b1 = new PP05_Book("Harry Potter");
        PP05_Book b2 = new PP05_Book("The Alchemist", "Paulo Coelho");
        b1.print();
        b2.print();
    }
}