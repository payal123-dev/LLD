package org.BookMyShow.Entity;

import org.BookMyShow.Payment.ShowPayment;

import java.util.List;
import java.util.UUID;

public class Booking {

    private final UUID bookingId;
    private final User user;
    private final Show show;
    private List<Integer> sealist;
    private ShowPayment payment;

    public Booking(User user, Show show, List<Integer> sealist, ShowPayment payment) {
        this.bookingId = UUID.randomUUID();
        this.user = user;
        this.show = show;
        this.sealist = sealist;
        this.payment = payment;
    }

    public User getUser() {
        return user;
    }

    public Show getShow() {
        return show;
    }

    public List<Integer> getSealist() {
        return sealist;
    }

    public ShowPayment getPayment() {
        return payment;
    }

    public UUID getBookingId() {
        return bookingId;
    }
}
