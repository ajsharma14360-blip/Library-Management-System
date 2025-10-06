import java.util.*;

public class LibraryManagementSystem {
    private static LibraryManager library = new LibraryManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");

        while (true) {
            try {
                showMenu();
                int choice = getIntInput("Enter your choice: ");

                switch (choice) {
                    case 1:
                        issueBook();
                        break;
                    case 2:
                        returnBook();
                        break;
                    case 3:
                        listAvailableBooks();
                        break;
                    case 4:
                        listAllBooks();
                        break;
                    case 5:
                        addBook();
                        break;
                    case 6:
                        addMember();
                        break;
                    case 7:
                        listMembers();
                        break;
                    case 8:
                        searchBook();
                        break;
                    case 9:
                        System.out.println("Thank you for using Library Management System!");
                        return;
                    default:
                        System.out.println("Invalid choice! Please enter 1-9.");
                }

                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();

            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
                scanner.nextLine();
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=== MENU ===");
        System.out.println("1. Issue Book");
        System.out.println("2. Return Book");
        System.out.println("3. List Available Books");
        System.out.println("4. List All Books");
        System.out.println("5. Add Book");
        System.out.println("6. Add Member");
        System.out.println("7. List Members");
        System.out.println("8. Search Book");
        System.out.println("9. Exit");
    }

    private static void issueBook() {
        try {
            System.out.println("\n=== ISSUE BOOK ===");

            int bookId = getIntInput("Enter Book ID: ");
            int memberId = getIntInput("Enter Member ID: ");

            if (library.issueBook(bookId, memberId)) {
                System.out.println("Book issued successfully!");
            } else {
                System.out.println("Failed to issue book!");
            }

        } catch (Exception e) {
            System.out.println("Error issuing book: " + e.getMessage());
        }
    }

    private static void returnBook() {
        try {
            System.out.println("\n=== RETURN BOOK ===");

            int bookId = getIntInput("Enter Book ID to return: ");

            if (library.returnBook(bookId)) {
                System.out.println("Book returned successfully!");
            } else {
                System.out.println("Failed to return book!");
            }

        } catch (Exception e) {
            System.out.println("Error returning book: " + e.getMessage());
        }
    }

    private static void listAvailableBooks() {
        library.listAvailableBooks();
    }

    private static void listAllBooks() {
        library.listAllBooks();
    }

    private static void addBook() {
        try {
            System.out.println("\n=== ADD BOOK ===");

            int bookId = getIntInput("Enter Book ID: ");

            System.out.print("Enter Book Title: ");
            String title = scanner.nextLine().trim();
            if (title.isEmpty()) {
                System.out.println("Title cannot be empty!");
                return;
            }

            System.out.print("Enter Author: ");
            String author = scanner.nextLine().trim();
            if (author.isEmpty()) {
                System.out.println("Author cannot be empty!");
                return;
            }

            if (library.addBook(bookId, title, author)) {
                System.out.println("Book added successfully!");
            } else {
                System.out.println("Failed to add book! Book ID might already exist.");
            }

        } catch (Exception e) {
            System.out.println("Error adding book: " + e.getMessage());
        }
    }

    private static void addMember() {
        try {
            System.out.println("\n=== ADD MEMBER ===");

            int memberId = getIntInput("Enter Member ID: ");

            System.out.print("Enter Member Name: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty!");
                return;
            }

            System.out.print("Enter Email: ");
            String email = scanner.nextLine().trim();
            if (email.isEmpty()) {
                System.out.println("Email cannot be empty!");
                return;
            }

            if (library.addMember(memberId, name, email)) {
                System.out.println("Member added successfully!");
            } else {
                System.out.println("Failed to add member! Member ID might already exist.");
            }

        } catch (Exception e) {
            System.out.println("Error adding member: " + e.getMessage());
        }
    }

    private static void listMembers() {
        library.listMembers();
    }

    private static void searchBook() {
        try {
            System.out.println("\n=== SEARCH BOOK ===");

            int bookId = getIntInput("Enter Book ID to search: ");
            Book book = library.findBook(bookId);

            if (book != null) {
                System.out.println("Book found:");
                System.out.println(book);
            } else {
                System.out.println("Book not found!");
            }

        } catch (Exception e) {
            System.out.println("Error searching book: " + e.getMessage());
        }
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();

                if (input.isEmpty()) {
                    System.out.println("Input cannot be empty! Please try again.");
                    continue;
                }

                int value = Integer.parseInt(input);
                if (value < 0) {
                    System.out.println("Please enter a positive number.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format! Please enter a valid integer.");
            } catch (Exception e) {
                System.out.println("Error reading input: " + e.getMessage());
            }
        }
    }
}