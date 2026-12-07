
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

// ================= BOOKS CLASS =================
class Books {
    private int bookId;
    private String bookName;
    private String bookAuthor;
    private String yearOfPub;
    private float price;
    private String status;

    public Books(int bookId, String bookName, String bookAuthor,
                 String yearOfPub, float price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
        this.yearOfPub = yearOfPub;
        this.price = price;
        this.status = "Available";
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public float getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // AddNewBooks()
    public void AddNewBooks(List<Books> books) {
        books.add(this);
        System.out.println("Book added successfully!");
    }

    // DeleteBooks()
    public void DeleteBooks(List<Books> books) {
        books.remove(this);
        System.out.println("Book deleted successfully!");
    }

    // DisplayBookDetails()
    public void DisplayBookDetails() {
        System.out.println("\nBook ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + bookAuthor);
        System.out.println("Year: " + yearOfPub);
        System.out.println("Price: " + price);
        System.out.println("Status: " + status);
    }

    // InquiryBook()
    public boolean InquiryBook() {
        return status.equalsIgnoreCase("Available");
    }
}


// ================= PUBLISHER CLASS =================
class Publisher {
    private int id;
    private String name;
    private String address;
    private String phoneNo;

    public Publisher(int id, String name, String address,
                     String phoneNo) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phoneNo = phoneNo;
    }

    // AddPub()
    public void AddPub(List<Publisher> publishers) {
        publishers.add(this);
        System.out.println("Publisher added successfully!");
    }

    // ModifyPub()
    public void ModifyPub(String newName, String newAddress,
                          String newPhoneNo) {
        name = newName;
        address = newAddress;
        phoneNo = newPhoneNo;
        System.out.println("Publisher information updated!");
    }

    // DeletePub()
    public void DeletePub(List<Publisher> publishers) {
        publishers.remove(this);
        System.out.println("Publisher deleted successfully!");
    }

    // OrderStatus()
    public void OrderStatus() {
        System.out.println("Publisher: " + name);
        System.out.println("Publisher ID: " + id);
        System.out.println("Address: " + address);
        System.out.println("Phone: " + phoneNo);
        System.out.println("Order status: Processing");
    }
}


// ================= USER CLASS =================
class User {
    private int userID;
    private String userName;
    private String userAddress;
    private String phoneNo;

    private List<Books> borrowedBooks = new ArrayList<>();

    public User(int userID, String userName,
                String userAddress, String phoneNo) {
        this.userID = userID;
        this.userName = userName;
        this.userAddress = userAddress;
        this.phoneNo = phoneNo;
    }

    // Borrow a book (additional supporting method)
    public void BorrowBook(Books book) {
        if (book.InquiryBook()) {
            borrowedBooks.add(book);
            book.setStatus("Borrowed");
            System.out.println(userName + " borrowed "
                               + book.getBookName());
        } else {
            System.out.println("Book is not available!");
        }
    }

    // ReturnBooks()
    public void ReturnBooks(Books book) {
        if (borrowedBooks.remove(book)) {
            book.setStatus("Available");
            System.out.println("Book returned successfully!");
        } else {
            System.out.println("This user did not borrow this book.");
        }
    }

    // PayFine(Date dt)
    public int PayFine(LocalDate dueDate) {
        LocalDate today = LocalDate.now();

        long overdueDays = ChronoUnit.DAYS.between(
            dueDate, today
        );

        int fine = (int) (Math.max(0, overdueDays) * 10);

        System.out.println("Fine amount: " + fine + " Taka");
        return fine;
    }

    // AddNewUser()
    public void AddNewUser(List<User> users) {
        users.add(this);
        System.out.println("User added successfully!");
    }

    // DeleteUser()
    public void DeleteUser(List<User> users) {
        users.remove(this);
        System.out.println("User deleted successfully!");
    }

    // UpdateDetails()
    public void UpdateDetails(String name, String address,
                              String phone) {
        userName = name;
        userAddress = address;
        phoneNo = phone;
        System.out.println("User details updated!");
    }

    // BookPurchase()
    public void BookPurchase(Books book) {
        if (book.InquiryBook()) {
            book.setStatus("Sold");
            System.out.println(userName + " purchased "
                               + book.getBookName());
        } else {
            System.out.println("Book is not available for purchase!");
        }
    }

    public int getUserID() {
        return userID;
    }

    public String getUserName() {
        return userName;
    }

    public void DisplayDetails() {
        System.out.println("User ID: " + userID);
        System.out.println("Name: " + userName);
        System.out.println("Address: " + userAddress);
        System.out.println("Phone: " + phoneNo);
    }
}


// ================= LIBRARIAN CLASS =================
class Librarian {
    private int id;
    private String name;

    private List<Books> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private List<Publisher> publishers = new ArrayList<>();

    public Librarian(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void DisplayDetails() {
        System.out.println("Librarian ID: " + id);
        System.out.println("Librarian name: " + name);
    }

    // SearchBook(name)
    public Books SearchBook(String name) {
        for (Books book : books) {
            if (book.getBookName().equalsIgnoreCase(name)) {
                System.out.println("Book found!");
                return book;
            }
        }

        System.out.println("Book not found!");
        return null;
    }

    // VerifyMember(id)
    public boolean VerifyMember(int id) {
        for (User user : users) {
            if (user.getUserID() == id) {
                System.out.println("Member verified: "
                                   + user.getUserName());
                return true;
            }
        }

        System.out.println("Member not found!");
        return false;
    }

    // OrderBooks()
    public void OrderBooks(Publisher publisher) {
        System.out.println("Ordering books from publisher...");
        publisher.OrderStatus();
    }

    // SellBooks()
    public void SellBooks(Books book, User user) {
        user.BookPurchase(book);
    }

    // Supporting methods for managing collections
    public void addBook(Books book) {
        book.AddNewBooks(books);
    }

    public void addUser(User user) {
        user.AddNewUser(users);
    }

    public void addPublisher(Publisher publisher) {
        publisher.AddPub(publishers);
    }

    public void displayAllBooks() {
        for (Books book : books) {
            book.DisplayBookDetails();
        }
    }
}


// ================= MAIN CLASS =================
public class LibraryManagementSystem {

    public static void main(String[] args) {

        // Creating Librarian
        Librarian librarian = new Librarian(101, "Rahim");

        // Creating Books
        Books book1 = new Books(
            1, "Java Programming", "Herbert Schildt",
            "2022", 800
        );

        Books book2 = new Books(
            2, "Clean Code", "Robert Martin",
            "2008", 1000
        );

        // Creating Publisher
        Publisher publisher = new Publisher(
            1, "Pearson", "Dhaka", "01712345678"
        );

        // Creating User
        User user = new User(
            1, "Arif", "Sylhet", "01812345678"
        );

        System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====");

        // Adding books, publisher and user
        librarian.addBook(book1);
        librarian.addBook(book2);
        librarian.addPublisher(publisher);
        librarian.addUser(user);

        System.out.println("\n===== LIBRARIAN =====");
        librarian.DisplayDetails();

        System.out.println("\n===== MEMBER DETAILS =====");
        user.DisplayDetails();

        // Display books
        System.out.println("\n===== ALL BOOKS =====");
        librarian.displayAllBooks();

        // Search book
        System.out.println("\n===== SEARCH BOOK =====");
        Books searchedBook = librarian.SearchBook("Java Programming");

        // Verify member
        System.out.println("\n===== VERIFY MEMBER =====");
        librarian.VerifyMember(1);

        // Borrow book
        System.out.println("\n===== BORROW BOOK =====");
        user.BorrowBook(searchedBook);

        // Return book
        System.out.println("\n===== RETURN BOOK =====");
        user.ReturnBooks(searchedBook);

        // Calculate fine
        System.out.println("\n===== PAY FINE =====");
        user.PayFine(LocalDate.now().minusDays(5));

        // Order books
        System.out.println("\n===== ORDER BOOKS =====");
        librarian.OrderBooks(publisher);

        // Purchase book
        System.out.println("\n===== BOOK PURCHASE =====");
        librarian.SellBooks(book2, user);
    }
}
