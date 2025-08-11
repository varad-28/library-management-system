
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void run() {
        int choice;
        do {
            System.out.println("\n==== Library Management System ====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Register User");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> addBook();
                case 2 -> viewBooks();
                case 3 -> registerUser();
                case 4 -> issueBook();
                case 5 -> returnBook();
            }
        } while (choice != 6);
    }

    private void addBook() {
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine();
        books.add(new Book(isbn, title, author));
        System.out.println("Book added successfully.");
    }

    private void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }
        books.forEach(System.out::println);
    }

    private void registerUser() {
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        users.add(new User(userId, name));
        System.out.println("User registered successfully.");
    }

    private void issueBook() {
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine();
        User user = findUserById(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine();
        Book book = findBookByIsbn(isbn);
        if (book == null || !book.isAvailable()) {
            System.out.println("Book not available.");
            return;
        }

        user.borrowBook(book);
        System.out.println("Book issued successfully.");
    }

    private void returnBook() {
        System.out.print("Enter User ID: ");
        String userId = scanner.nextLine();
        User user = findUserById(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine();
        Book book = findBookByIsbn(isbn);
        if (book == null || !user.getBorrowedBooks().contains(book)) {
            System.out.println("Book not found in user's borrowed list.");
            return;
        }

        user.returnBook(book);
        System.out.println("Book returned successfully.");
    }

    private User findUserById(String userId) {
        for (User user : users) {
            if (user.getUserId().equals(userId)) return user;
        }
        return null;
    }

    private Book findBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) return book;
        }
        return null;
    }
}
