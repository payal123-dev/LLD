package Manager;

import Entity.Reservation;
import Entity.User;
import Repository.ReservationRepository;
import enums.ReservationStatus;
import enums.ReservationType;

import java.time.LocalDate;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class ReservationManager {
    private final VehicleManager vehicleManager;
    private final ReservationRepository reservationRepository;

    private final AtomicInteger reservationIdGenerator = new AtomicInteger(20000);

    public ReservationManager(VehicleManager vehicleManager) {
        this.vehicleManager=vehicleManager;
        this.reservationRepository = new ReservationRepository();
        this.vehicleManager.setReservationRepository(this.reservationRepository);
    }

    public Optional<Reservation> findByID(int reservationId) {

        return reservationRepository.findById(reservationId);
    }


    public Reservation createReservation(int vehicleId, User user, LocalDate from, LocalDate to, ReservationType reservationType)
    {
        int resId=reservationIdGenerator.getAndIncrement();
        boolean reserved= vehicleManager.reserve(vehicleId,resId,from,to);
        if (!reserved) {
            throw new RuntimeException("Vehicle not available for selected dates");
        }

        Reservation reservation=new Reservation(resId,from,to,user.getUserId(),vehicleId,reservationType);
        reservationRepository.save(reservation);
        return reservation;
    }

    public void cancelReservation(int reservationId) {
        Optional<Reservation> opt = reservationRepository.findById(reservationId);
        if (!opt.isPresent()) {
            throw new RuntimeException("Reservation not found");
        }

        Reservation r = opt.get();
        r.setReservationStatus(ReservationStatus.CANCELLED);
        vehicleManager.releaseVehicle(r.getVehicleId(),r.getReservationId());
        reservationRepository.remove(reservationId);
    }

    public void startTrip(int resId)
    {
        Reservation r = reservationRepository.findById(resId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
        r.setReservationStatus(ReservationStatus.IN_USE);
    }

    public void submitVehicle(int resId)
    {
        Reservation r = reservationRepository.findById(resId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
        r.setReservationStatus(ReservationStatus.COMPLETED);

        vehicleManager.releaseVehicle(r.getVehicleId(),r.getReservationId());

    }

    public void remove(int reservationId) {
        reservationRepository.remove(reservationId);
    }

}
