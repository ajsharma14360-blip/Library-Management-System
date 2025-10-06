import java.io.Serializable;

class Book implements Serializable {
    private int bookId;
    private String title;
    private String author;
    private boolean isAvailable;
    private String issuedTo;

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
        this.issuedTo = "";
    }

    // Getters
    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return isAvailable; }
    public String getIssuedTo() { return issuedTo; }

    // Setters
    public void setAvailable(boolean available) { this.isAvailable = available; }
    public void setIssuedTo(String issuedTo) { this.issuedTo = issuedTo; }

    @Override
    public String toString() {
        String status = isAvailable ? "Available" : "Issued to: " + issuedTo;
        return String.format("ID: %d | Title: %s | Author: %s | Status: %s",
                bookId, title, author, status);
    }
}

class Member {
    private int memberId;
    private String name;
    private String email;
    private int booksIssued;

    public Member(int memberId, String name, String email) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.booksIssued = 0;
    }

    // Getters
    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getBooksIssued() { return booksIssued; }

    // Setters
    public void setBooksIssued(int booksIssued) { this.booksIssued = booksIssued; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Email: %s | Books Issued: %d",
                memberId, name, email, booksIssued);
    }
}