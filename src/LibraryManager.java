import java.util.*;
import java.io.*;

public class LibraryManager {
    private Map<Integer, Book> books;
    private Map<Integer, Member> members;
    private final String booksFile = "books.txt";
    private final String membersFile = "members.txt";

    public LibraryManager() {
        books = new HashMap<>();
        members = new HashMap<>();
        loadData();
        initializeDefaultData();
    }

    private void initializeDefaultData() {
        try {
            if (books.isEmpty()) {
                addBook(1, "The Great Gatsby", "F. Scott Fitzgerald");
                addBook(2, "To Kill a Mockingbird", "Harper Lee");
                addBook(3, "1984", "George Orwell");
                addBook(4, "Pride and Prejudice", "Jane Austen");
                addBook(5, "The Catcher in the Rye", "J.D. Salinger");
            }

            if (members.isEmpty()) {
                addMember(101, "John Doe", "john@email.com");
                addMember(102, "Jane Smith", "jane@email.com");
                addMember(103, "Bob Johnson", "bob@email.com");
            }
        } catch (Exception e) {
            System.out.println("Error initializing default data: " + e.getMessage());
        }
    }

    public boolean addBook(int bookId, String title, String author) {
        try {
            if (books.containsKey(bookId)) {
                return false;
            }
            books.put(bookId, new Book(bookId, title, author));
            saveData();
            return true;
        } catch (Exception e) {
            System.out.println("Error adding book: " + e.getMessage());
            return false;
        }
    }

    public boolean addMember(int memberId, String name, String email) {
        try {
            if (members.containsKey(memberId)) {
                return false;
            }
            members.put(memberId, new Member(memberId, name, email));
            saveData();
            return true;
        } catch (Exception e) {
            System.out.println("Error adding member: " + e.getMessage());
            return false;
        }
    }

    public boolean issueBook(int bookId, int memberId) {
        try {
            Book book = books.get(bookId);
            Member member = members.get(memberId);

            if (book == null) {
                System.out.println("Book not found!");
                return false;
            }

            if (member == null) {
                System.out.println("Member not found!");
                return false;
            }

            if (!book.isAvailable()) {
                System.out.println("Book is already issued!");
                return false;
            }

            if (member.getBooksIssued() >= 3) {
                System.out.println("Member has reached maximum book limit (3 books)!");
                return false;
            }

            book.setAvailable(false);
            book.setIssuedTo(member.getName());
            member.setBooksIssued(member.getBooksIssued() + 1);
            saveData();
            return true;

        } catch (Exception e) {
            System.out.println("Error issuing book: " + e.getMessage());
            return false;
        }
    }

    public boolean returnBook(int bookId) {
        try {
            Book book = books.get(bookId);

            if (book == null) {
                System.out.println("Book not found!");
                return false;
            }

            if (book.isAvailable()) {
                System.out.println("Book is not issued!");
                return false;
            }

            // Find the member who issued this book
            String memberName = book.getIssuedTo();
            Member member = null;
            for (Member m : members.values()) {
                if (m.getName().equals(memberName)) {
                    member = m;
                    break;
                }
            }

            book.setAvailable(true);
            book.setIssuedTo("");

            if (member != null) {
                member.setBooksIssued(Math.max(0, member.getBooksIssued() - 1));
            }

            saveData();
            return true;

        } catch (Exception e) {
            System.out.println("Error returning book: " + e.getMessage());
            return false;
        }
    }

    public void listAvailableBooks() {
        try {
            System.out.println("\n=== AVAILABLE BOOKS ===");
            boolean found = false;

            for (Book book : books.values()) {
                if (book.isAvailable()) {
                    System.out.println(book);
                    found = true;
                }
            }

            if (!found) {
                System.out.println("No books available.");
            }
        } catch (Exception e) {
            System.out.println("Error listing books: " + e.getMessage());
        }
    }

    public void listAllBooks() {
        try {
            System.out.println("\n=== ALL BOOKS ===");
            if (books.isEmpty()) {
                System.out.println("No books in library.");
                return;
            }

            for (Book book : books.values()) {
                System.out.println(book);
            }
        } catch (Exception e) {
            System.out.println("Error listing all books: " + e.getMessage());
        }
    }

    public void listMembers() {
        try {
            System.out.println("\n=== ALL MEMBERS ===");
            if (members.isEmpty()) {
                System.out.println("No members registered.");
                return;
            }

            for (Member member : members.values()) {
                System.out.println(member);
            }
        } catch (Exception e) {
            System.out.println("Error listing members: " + e.getMessage());
        }
    }

    public Book findBook(int bookId) {
        try {
            return books.get(bookId);
        } catch (Exception e) {
            System.out.println("Error finding book: " + e.getMessage());
            return null;
        }
    }

    public Member findMember(int memberId) {
        try {
            return members.get(memberId);
        } catch (Exception e) {
            System.out.println("Error finding member: " + e.getMessage());
            return null;
        }
    }

    private void saveData() {
        try {
            // Save books
            try (PrintWriter writer = new PrintWriter(new FileWriter(booksFile))) {
                for (Book book : books.values()) {
                    writer.println(book.getBookId() + "," + book.getTitle() + "," +
                            book.getAuthor() + "," + book.isAvailable() + "," +
                            book.getIssuedTo());
                }
            }

            // Save members
            try (PrintWriter writer = new PrintWriter(new FileWriter(membersFile))) {
                for (Member member : members.values()) {
                    writer.println(member.getMemberId() + "," + member.getName() + "," +
                            member.getEmail() + "," + member.getBooksIssued());
                }
            }
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private void loadData() {
        try {
            // Load books
            try (BufferedReader reader = new BufferedReader(new FileReader(booksFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 4) {
                        try {
                            int id = Integer.parseInt(parts[0]);
                            String title = parts[1];
                            String author = parts[2];
                            boolean available = Boolean.parseBoolean(parts[3]);
                            String issuedTo = parts.length > 4 ? parts[4] : "";

                            Book book = new Book(id, title, author);
                            book.setAvailable(available);
                            book.setIssuedTo(issuedTo);
                            books.put(id, book);
                        } catch (NumberFormatException e) {
                            System.out.println("Skipping invalid book record: " + line);
                        }
                    }
                }
            } catch (FileNotFoundException e) {
                // File doesn't exist yet
            }

            // Load members
            try (BufferedReader reader = new BufferedReader(new FileReader(membersFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length >= 3) {
                        try {
                            int id = Integer.parseInt(parts[0]);
                            String name = parts[1];
                            String email = parts[2];
                            int booksIssued = parts.length > 3 ? Integer.parseInt(parts[3]) : 0;

                            Member member = new Member(id, name, email);
                            member.setBooksIssued(booksIssued);
                            members.put(id, member);
                        } catch (NumberFormatException e) {
                            System.out.println("Skipping invalid member record: " + line);
                        }
                    }
                }
            } catch (FileNotFoundException e) {
                // File doesn't exist yet
            }
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}
