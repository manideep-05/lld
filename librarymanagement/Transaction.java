package librarymanagement;

import java.time.LocalDate;


public class Transaction {

    private Book book;
    private User user;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public Transaction (Book book,User user,LocalDate issueDate, LocalDate dueDate){
        this.book = book;
        this.user = user;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    public Book getBook() { return book; }
    public User getUser() { return user; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public LocalDate getIssuDate(){return issueDate;}

    public void returnBook(){
        this.returnDate = LocalDate.now();
        book.returnCopy();
    }

     @Override
    public String toString() {
        return "Transaction{" +
               "book=" + book.getTitle() +
               ", user=" + user.getName() +
               ", issueDate=" + issueDate +
               ", dueDate=" + dueDate +
               ", returnDate=" + returnDate +
               '}';
    }
    
}
