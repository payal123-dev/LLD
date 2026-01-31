package Entity;

import enums.ReservationStatus;
import enums.ReservationType;

import java.time.LocalDate;

public class Reservation {
    private final int reservationId;
    private final LocalDate from;
    private final LocalDate to;
    private final int vehicleId;
    private final int userId;

    public Reservation(int reservationId, LocalDate from, LocalDate to, int userId, int vehicleId,ReservationType reservationType) {
        this.reservationId = reservationId;
        this.from = from;
        this.to = to;
        this.vehicleId = vehicleId;
        this.userId = userId;
        this.reservationType=reservationType;
        reservationStatus=ReservationStatus.SCHEDULED;

    }

    ReservationStatus reservationStatus;
    ReservationType reservationType;

    public int getReservationId() {
        return reservationId;
    }

    public LocalDate getFrom() {
        return from;
    }

    public LocalDate getTo() {
        return to;
    }

    public int getVehicleId() {
        return vehicleId;
    }

    public int getUserId() {
        return userId;
    }

    public ReservationStatus getReservationStatus() {
        return reservationStatus;
    }

    public ReservationType getReservationType() {
        return reservationType;
    }

    public void setReservationStatus(ReservationStatus reservationStatus) {
        this.reservationStatus = reservationStatus;
    }

    public void setReservationType(ReservationType reservationType) {
        this.reservationType = reservationType;
    }
}
