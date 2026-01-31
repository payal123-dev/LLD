package org.BookMyShow.Entity;

import java.util.Objects;

public class Location {
    private final String city;
    private final String state;
    private final int pincode;

    public Location(String city, String state, int pincode) {
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public int getPincode() {
        return pincode;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Location)) return false;
        Location location = (Location) o;
        return getPincode() == location.getPincode() && Objects.equals(getCity(), location.getCity()) && Objects.equals(getState(), location.getState());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getCity(), getState(), getPincode());
    }
}
