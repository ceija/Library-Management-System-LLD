package service;

import model.Book;
import model.BookStatus;
import model.Member;
import repository.Library;

public class IssueService {

    private Library library;

    public IssueService(Library library) {
        this.library = library;
    }

    public void issueBook(String bookId, String memberId) {
        Book book = library.getBook(bookId);
        Member member = library.getMember(memberId);

        if (book == null || member == null) {
            System.out.println("Invalid book or member.");
            return;
        }

        if (book.getStatus() == BookStatus.ISSUED) {
            System.out.println("Book already issued.");
            return;
        }

        book.issueBook();
        System.out.println("Book issued to " + member.getName());
    }

    public void returnBook(String bookId) {
        Book book = library.getBook(bookId);

        if (book == null) {
            System.out.println("Invalid book ID.");
            return;
        }

        book.returnBook();
        System.out.println("Book returned successfully.");
    }
}
