package Entity;

public class Address {

    int pincode;
    String city;
    String State;

    public Address(int pincode, String city, String state) {
        this.pincode = pincode;
        this.city = city;
        State = state;
    }

    public int getPincode() {
        return pincode;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return State;
    }
}
