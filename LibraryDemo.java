public class LibraryDemo {
    public static void main(String[] args) {
        Library library = new Library();
 
        library.addBook(new Book("ISBN-001", "Starting Campus life"));
        library.addBook(new Book("ISBN-002", "Excel in Java", "Kisige Elvis"));
        library.addBook(new Book("ISBN-003", "OOP made easy", "K.E.Elvinsky"));
 
        library.registerMember(new Member("M001", "Alice Nakato"));
        library.registerMember(new Member("M002", "Brian Okello"));
 
        System.out.println("\n--- STATE BEFORE LENDING ---");
        library.printAllBooks();
        library.printAllMembers();
        library.printAllLoans();
 
        System.out.println("\n--- LENDING ---");
        library.lendBook("M001","ISBN-001","2025-06-01","2025-06-15");
        library.lendBook("M002","ISBN-002","2025-06-02","2025-06-16");
 
        System.out.println("\n--- DUPLICATE LOAN (should be rejected) ---");
        library.lendBook("M002","ISBN-001","2025-06-03","2025-06-17");
 
        System.out.println("\n--- STATE AFTER LENDING ---");
        library.printAllBooks();
        library.printAllMembers();
        library.printAllLoans();
 
        library.returnBook("ISBN-001");
        library.printAllBooks();
        library.printAllLoans();
 
        library.searchByTitle("Excel");
    }
}
