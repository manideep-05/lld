package librarymanagement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Library {
    private String name;
    private Address address;
   // private List<Book> totalBooks;
    private List<Transaction> allTransactions ;
    public Library (String name,Address address){
        this.name = name;
        this.address = address;
        this.booksByBookNumber = new HashMap<>();
        this.booksByTitle = new HashMap<>();
        this.booksByAuthor = new HashMap<>();
        this.allTransactions = new ArrayList<>();
    }


    public String getName() {
        return name;
    }



    public Address getAddress() {
        return address;
    }

    private Map<String,Book> booksByBookNumber = new HashMap<>();
    private Map<String, List<Book>> booksByTitle = new HashMap<>();
    private Map<String, List<Book>> booksByAuthor = new HashMap<>();
    
    public void  addBook(Book newBook, int count){

        if(booksByBookNumber.containsKey(newBook.getBookNumber())){
            Book existing = booksByBookNumber.get(newBook.getBookNumber());
            existing.addCopies(count);
            System.out.println(count + " copies added to " + existing.getTitle());
        }else {
            newBook.addCopies(count);
            booksByBookNumber.put(newBook.getBookNumber(),newBook);
            booksByAuthor.computeIfAbsent(newBook.getAuthor().toLowerCase(),k->new ArrayList<>()).add(newBook);
            booksByTitle.computeIfAbsent(newBook.getTitle().toLowerCase(),k->new ArrayList<>()).add(newBook);

            System.out.println("New book added: " + newBook.getTitle() + " with " + count + " copies");
        }

    }



    public List<Book> searchBook(String keyword,SearchStrategy strategy){
        return strategy.search(booksByBookNumber.values(), keyword);
    }



    public void issueBook(String issuingBookNumber ,User user,long noOfDaysBookedIsIssued){

        Book issuingbook = booksByBookNumber.get(issuingBookNumber);

        if(issuingbook == null){
             System.out.println("Book not found");
            return;
        }

        if(issuingbook.isAvailable()){
                issuingbook.issueCopy();
                Transaction curreTranscation = new Transaction(issuingbook,user,LocalDate.now(),LocalDate.now().plusDays(noOfDaysBookedIsIssued));
                allTransactions.add(curreTranscation);
                System.out.println("Book issued: "+issuingbook.getTitle()+" to "+user.getName());
                return;
        }
        else{
            System.out.println("Book not available for IssuingBookNumber: " + issuingBookNumber);
            ReservationRequest request = new ReservationRequest(user, noOfDaysBookedIsIssued);
            issuingbook.addReservation(request);
        }

    }
    public void returnBook(String issuingBookNumber, User user){

        for(Transaction transcation : allTransactions){
            if(transcation.getBook().getBookNumber().equals(issuingBookNumber) && transcation.getUser().getMemberId().equals(user.getMemberId()) && transcation.getReturnDate() == null){
                transcation.returnBook();
                System.out.println("Book returned: " + transcation.getBook().getTitle() + " by " + user.getName());

                if (transcation.getBook().hasReservation()) {
                    ReservationRequest request = transcation.getBook().getNextReservation();
                    System.out.println("Book reserved for next user: " + request.getUser().getName());
                    issueBook(issuingBookNumber, request.getUser(),request.getNoOfDaysBookedIsIssued()); // automatically issue to next user
                }
                return;

            }
        }
        System.out.println("No active transaction found for this book and user.");


    }

    public void viewBooks() {
        for (Book b : booksByBookNumber.values()) {
            System.out.println(b);
        }
    }

    // View all transactions
    public void viewTransactions() {
        for (Transaction t : allTransactions) {
            System.out.println(t);
        }
    }
    
}
