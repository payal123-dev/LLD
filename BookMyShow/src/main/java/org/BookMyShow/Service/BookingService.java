package org.BookMyShow.Service;

import org.BookMyShow.Entity.Booking;
import org.BookMyShow.Entity.Seat;
import org.BookMyShow.Entity.Show;
import org.BookMyShow.Entity.User;
import org.BookMyShow.Payment.ShowPayment;
import org.BookMyShow.enums.PaymentStatus;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

public class BookingService {

    private final Map<UUID, Booking> bookings = new HashMap<>();
    public Booking bookSeatsforShow(User user, Show show, List<Integer> seatIds)
    {
        if(!show.lockSeats(seatIds))
            throw new RuntimeException("seats unavailable");
        ShowPayment payment = new ShowPayment(PaymentStatus.SUCCESS);

        if(payment.getStatus()==PaymentStatus.SUCCESS)
        {
            show.confirmSeats(seatIds);
            Booking booking=new Booking(user,show,seatIds,payment);
            bookings.put(booking.getBookingId(),booking);
            return booking;
        }
        else {
            show.releaseSeats(seatIds);
            throw new RuntimeException("Payment failed");
        }
    }

    public Booking getBooking(UUID bookingId) {
        return bookings.get(bookingId);
    }

    public List<Booking> getBookingsForUser(User user) {
        return bookings.values()
                .stream()
                .filter(b -> b.getUser().equals(user))
                .collect(Collectors.toList());
    }


}
