import java.util.*;

class Book {
    String title;
    String author;
    boolean borrowed;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.borrowed = false;
    }

    void displayInfo() {
        System.out.println(title + " by " + author + (borrowed ? " [Borrowed]" : ""));
    }
}

public class LibrarySystem {
    static ArrayList<Book> books = new ArrayList<>();

    static void addBook(String t, String a) {
        books.add(new Book(t, a));
        System.out.println("Book added.");
    }

    static void removeBook(String t) {
        boolean removed = books.removeIf(b -> b.title.equalsIgnoreCase(t));
        System.out.println(removed ? "Book removed." : "Book not found.");
    }

    static void borrowBook(String t) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(t) && !b.borrowed) {
                b.borrowed = true;
                System.out.println("Borrowed: " + b.title);
                return;
            }
        }
        System.out.println("Book not available.");
    }

    static void showBooks() {
        if (books.isEmpty()) System.out.println("No books.");
        else for (Book b : books) b.displayInfo();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.Add 2.Remove 3.Borrow 4.Show 5.Exit");
            int c = sc.nextInt();
            sc.nextLine(); // clear leftover newline

            if (c == 1) {
                System.out.print("Title: ");
                String t = sc.nextLine();
                System.out.print("Author: ");
                String a = sc.nextLine();
                addBook(t, a);
            } else if (c == 2) {
                System.out.print("Title: ");
                String t = sc.nextLine();
                removeBook(t);
            } else if (c == 3) {
                System.out.print("Title: ");
                String t = sc.nextLine();
                borrowBook(t);
            } else if (c == 4) {
                showBooks();
            } else if (c == 5) break;
        }
        sc.close();
    }
}
