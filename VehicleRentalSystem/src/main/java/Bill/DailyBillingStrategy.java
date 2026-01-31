package Bill;

import Entity.Reservation;
import Entity.Vehicle;
import Manager.VehicleManager;

import java.time.temporal.ChronoUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class DailyBillingStrategy implements BillingStrategy{

    private final VehicleManager vehicleManager;
    private final AtomicInteger billIdGenerator = new AtomicInteger(5000);
    public DailyBillingStrategy(VehicleManager vehicleManager) {
        this.vehicleManager = vehicleManager;
    }

    @Override
    public Bill generateBill(Reservation reservation) {

        long days = ChronoUnit.DAYS.between(
                reservation.getFrom(),
                reservation.getTo()
        ) + 1;

        Vehicle vehicle=vehicleManager.getVehicle(reservation.getVehicleId()).get();
        double amount=days*vehicle.getDailyCost();
        return new Bill(billIdGenerator.getAndIncrement(), reservation.getReservationId(),amount);
    }
}
