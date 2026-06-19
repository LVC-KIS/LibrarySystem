import java.util.ArrayList;
 
public class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<Loan> loans;
 
    public Library() {
        books   = new ArrayList<Book>();
        members = new ArrayList<Member>();
        loans   = new ArrayList<Loan>();
    }
 
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }
 
    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Member registered: " + member.getName());
    }
 
    public void lendBook(String memberId, String isbn,
                         String borrowDate, String dueDate) {
        Member member = findMember(memberId);
        if (member == null) {
            System.out.println("ERROR: Member not found."); return;
        }
        Book book = findBook(isbn);
        if (book == null) {
            System.out.println("ERROR: Book not found."); return;
        }
        if (!book.isAvailable()) {
            System.out.println("REJECTED: '" + book.getTitle() +
                "' is already on loan. Cannot lend."); return;
        }
        Loan loan = new Loan(member, book, borrowDate, dueDate);
        book.setAvailable(false);
        member.addLoan(loan);
        loans.add(loan);
        System.out.println("SUCCESS: '" + book.getTitle() +
            "' lent to " + member.getName() + ". Due: " + dueDate);
    }
 
    public void returnBook(String isbn) {
        Book book = findBook(isbn);
        if (book == null) {
            System.out.println("ERROR: Book not found."); return;
        }
        Loan loanToRemove = null;
        for (int i = 0; i < loans.size(); i++) {
            if (loans.get(i).getBook().getIsbn().equals(isbn)) {
                loanToRemove = loans.get(i); break;
            }
        }
        if (loanToRemove == null) {
            System.out.println("ERROR: No active loan found."); return;
        }
        loanToRemove.getMember().removeLoan(loanToRemove);
        loans.remove(loanToRemove);
        book.setAvailable(true);
        System.out.println("SUCCESS: '" + book.getTitle() + "' returned.");
    }
 
    public void searchByTitle(String title) {
        System.out.println("\n--- Search: " + title + " ---");
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getTitle().toLowerCase().contains(title.toLowerCase()))
                System.out.println(books.get(i));
        }
    }
 
    public void printAllBooks() {
        System.out.println("\n=== ALL BOOKS ===");
        for (int i = 0; i < books.size(); i++) System.out.println(books.get(i));
    }
 
    public void printAllMembers() {
        System.out.println("\n=== ALL MEMBERS ===");
        for (int i = 0; i < members.size(); i++) System.out.println(members.get(i));
    }
 
    public void printAllLoans() {
        System.out.println("\n=== ACTIVE LOANS ===");
        if (loans.isEmpty()) System.out.println("No active loans.");
        else for (int i = 0; i < loans.size(); i++) System.out.println(loans.get(i));
    }
 
    private Member findMember(String id) {
        for (int i = 0; i < members.size(); i++)
            if (members.get(i).getMemberId().equals(id)) return members.get(i);
        return null;
    }
 
    private Book findBook(String isbn) {
        for (int i = 0; i < books.size(); i++)
            if (books.get(i).getIsbn().equals(isbn)) return books.get(i);
        return null;
    }
}
