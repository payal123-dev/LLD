package org.BookMyShow.Entity;

import org.BookMyShow.enums.SeatType;

public class Seat {

    private final int seatNo;
    private final SeatType seatType;

    public Seat(int seatNo, SeatType seatType) {
        this.seatNo = seatNo;
        this.seatType = seatType;
    }

    public int getSeatNo() {
        return seatNo;
    }

    public SeatType getSeatType() {
        return seatType;
    }
}
