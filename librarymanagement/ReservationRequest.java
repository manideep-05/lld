package librarymanagement;

public class ReservationRequest {

    private User user;
    private long noOfDaysBookedIsIssued;
    
    public ReservationRequest(User user, long noOfDaysBookedIsIssued) {
        this.user = user;
        this.noOfDaysBookedIsIssued = noOfDaysBookedIsIssued;
    }
    
    public User getUser() {
        return user;
    }
    public long getNoOfDaysBookedIsIssued() {
        return noOfDaysBookedIsIssued;
    }
    

}
