import model.Book;
import model.Member;
import repository.Library;
import service.IssueService;

public class Main {
    public static void main(String[] args) {

        Library library = new Library();
        IssueService issueService = new IssueService(library);

        Book book1 = new Book("B101", "Clean Code", "Robert Martin");
        Book book2 = new Book("B102", "Effective Java", "Joshua Bloch");

        Member member1 = new Member("M001", "Ceija");

        library.addBook(book1);
        library.addBook(book2);
        library.addMember(member1);

        issueService.issueBook("B101", "M001");
        issueService.issueBook("B101", "M001"); // should fail
        issueService.returnBook("B101");
    }
}
