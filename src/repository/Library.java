package repository;

import model.Book;
import model.Member;

import java.util.HashMap;
import java.util.Map;

public class Library {
    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();

    public void addBook(Book book) {
        books.put(book.getBookId(), book);
    }

    public void addMember(Member member) {
        members.put(member.getMemberId(), member);
    }

    public Book getBook(String bookId) {
        return books.get(bookId);
    }

    public Member getMember(String memberId) {
        return members.get(memberId);
    }
}

