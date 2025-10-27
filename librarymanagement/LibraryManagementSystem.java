package librarymanagement;

import java.util.List;


public class LibraryManagementSystem {

    public static void main(String[] args){
        Address librarAddress = new Address();
        librarAddress.setPlace("MANIT");
        librarAddress.setCity("Bhopal");
        librarAddress.setCountry("India");
        librarAddress.setState("MP");
        librarAddress.setPincode("462003");

        Library library = new Library("MANIT Library",librarAddress);

        User alice = new User("Alice", "U001");
        User bob = new User("Bob", "U002");
        Librarian librarian = new Librarian("Librarian John", "L001");

        // Add books
        Book javaBook = new Book("Java Programming", "John Doe", "ISBN001", 0);
        Book dsBook = new Book("Data Structures", "Jane Smith", "ISBN002", 0);

        library.addBook(javaBook, 2); // 2 copies
        library.addBook(dsBook, 1);   // 1 copy

        library.viewBooks();

        // Issue books
        library.issueBook("ISBN001", alice,10);
        library.issueBook("ISBN001", bob,5);
        library.issueBook("ISBN001", new User("Charlie", "U003"),12); // goes to reservation queue

        library.viewTransactions();

        // Return book
        library.returnBook("ISBN001", alice);

        library.viewBooks();
        library.viewTransactions();

        List<Book> results = library.searchBook("Java", new SearchByTitle());
        System.out.println("Search by title:");
        results.forEach(System.out::println);

        results = library.searchBook("Jane", new SearchByAuthor());
        System.out.println("Search by author:");
        results.forEach(System.out::println);



    }
    
}
