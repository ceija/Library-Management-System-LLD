package model;

public class Book {
    private String bookId;
    private String title;
    private String author;
    private BookStatus status;

    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.status = BookStatus.AVAILABLE;
    }

    public String getBookId() {
        return bookId;
    }

    public BookStatus getStatus() {
        return status;
    }

    public void issueBook() {
        this.status = BookStatus.ISSUED;
    }

    public void returnBook() {
        this.status = BookStatus.AVAILABLE;
    }

    @Override
    public String toString() {
        return bookId + " | " + title + " | " + author + " | " + status;
    }
}

