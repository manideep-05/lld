package librarymanagement;

import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;



class Book {
    private final String title;
    private final String author;
    private final String bookNumber;
    private int totalCopies;
    private int availableCopies;
    private BookStatus status;

    //Queue of users waiting for this book

    private Queue<ReservationRequest> reservationQueue = new LinkedList<>();

    public Book(String title, String author, String bookNumber,int totalCopies) {
        this.title = title;
        this.author = author;
        this.bookNumber = bookNumber;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
        this.status = totalCopies > 0 ? BookStatus.AVAILABLE :BookStatus.RESERVED;
    } 

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return "Book [title=" + title + ", author=" + author + ", bookNumber=" + bookNumber + ", availableCopies="
                + availableCopies + "]";
    }

    public String getBookNumber() {
        return bookNumber;
    }

    public boolean isAvailable() {
        return availableCopies>0;
    }

    public void issueCopy(){
        if(availableCopies>0)
        {
            availableCopies --;
            if(availableCopies == 0) status = BookStatus.RESERVED;
        }else{
            throw new RuntimeException("No copies available to issue");
        }
    }
    public void returnCopy(){
        if(availableCopies< totalCopies){
            availableCopies++;
            status = BookStatus.AVAILABLE;

        }
    }
    public void addCopies(int count){
         totalCopies += count;
         availableCopies += count;
    }

    public void addReservation(ReservationRequest request) {
        reservationQueue.add(request);
    }

    public boolean hasReservation() {
        return !reservationQueue.isEmpty();
    }

     public ReservationRequest getNextReservation() {
        return reservationQueue.poll();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        return bookNumber.equals(((Book) o).bookNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookNumber);
    }

}