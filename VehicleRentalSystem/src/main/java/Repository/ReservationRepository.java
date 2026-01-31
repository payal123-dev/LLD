package Repository;

import Entity.Reservation;
import enums.ReservationStatus;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class ReservationRepository {
    ConcurrentHashMap<Integer, Reservation> reservationConcurrentHashMap;
    public ReservationRepository() {
        this.reservationConcurrentHashMap = new ConcurrentHashMap<>();
    }


    public void save(Reservation reservation)
    {
        reservationConcurrentHashMap.put(reservation.getReservationId(),reservation);
    }

    public Optional<Reservation> findById(int resId)
    {
        return Optional.ofNullable(reservationConcurrentHashMap.get(resId));
    }

    public void remove(int reservationId) {
        reservationConcurrentHashMap.remove(reservationId);
    }
}
