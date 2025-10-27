package librarymanagement;

public class Address {

    private String place;
    private String city;
    private String pincode;
    private String state;
    private String country;

     public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

     @Override
    public String toString() {
        return "{Address " +
               "place='" + place + '\'' +
               ", city='" + city + '\'' +
               ", state='" + state + '\'' +
               ", Country=" + country +
                ", pincode=" + pincode +
               '}';
    }

    
}
