import java.util.Scanner;

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        library.addBook(new Book(1, "Java"));
        library.addBook(new Book(2, "OOP Concepts"));
        library.addUser(new User(101, "Pratik"));
        library.addUser(new User(102, "Pravin"));

        int choice;
        do {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Show Books");
            System.out.println("2. Show Users");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: library.showBooks();
                case 2: library.showUsers();
                case 3: {
                    System.out.print("Enter Book ID to issue: ");
                    int bookId = sc.nextInt();
                    library.issueBook(bookId);
                }
                case 4: {
                    System.out.print("Enter Book ID to return: ");
                    int bookId = sc.nextInt();
                    library.returnBook(bookId);
                }
                case 5: System.out.println("Exiting...");
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 5);
    }
}
