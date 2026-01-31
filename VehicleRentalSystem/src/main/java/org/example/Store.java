package org.example;

import Bill.Bill;
import Bill.BillingManager;
import Bill.BillingStrategy;
import Bill.DailyBillingStrategy;
import Entity.Reservation;
import Entity.User;
import Entity.Vehicle;
import Manager.ReservationManager;
import Manager.VehicleManager;
import Payment.Payment;
import Payment.PaymentManager;
import Payment.PaymentStrategy;
import Payment.UpiPaymentStrategy;
import enums.ReservationType;
import enums.VehicleType;

import java.time.LocalDate;
import java.util.List;

public class Store {
    private final int storeId;
    private final VehicleManager vehicleManager;
    private final ReservationManager reservationManager;

    private final PaymentManager paymentManager;
    private final BillingManager billingManager;

    private final Location storeLocation;


    public Store(int storeId,Location storeLocation) {
        this.storeId = storeId;
        this.vehicleManager = new VehicleManager();
        this.reservationManager = new ReservationManager(vehicleManager);
        this.paymentManager = new PaymentManager(new UpiPaymentStrategy());
        this.billingManager = new BillingManager(new DailyBillingStrategy(vehicleManager));
        this.storeLocation = storeLocation;
    }

    public List<Vehicle> getVehicles(VehicleType type, LocalDate from, LocalDate to) {
        return vehicleManager.getAvailableVehicles(type, from, to);
    }

    public Reservation createReservation(int vehicleId, User user, LocalDate from, LocalDate to,
                                         ReservationType type) throws Exception {
        return reservationManager.createReservation(vehicleId, user, from, to, type);
    }

    public void cancelReservation(int reservationId) {
        reservationManager.cancelReservation(reservationId);
    }

    public void startTrip(int reservationId) {
        reservationManager.startTrip(reservationId);
    }

    public void submitVehicle(int reservationId) {
        reservationManager.submitVehicle(reservationId);
    }

    public Bill generateBill(int reservationId, BillingStrategy billingStrategy) {
        Reservation r = reservationManager.findByID(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        billingManager.setBillingStrategy(billingStrategy);
        return billingManager.createBill(r);
    }

    public Payment makePayment(Bill bill, PaymentStrategy paymentStrategy, double paymentAmount) {

        paymentManager.setPaymentStrategy(paymentStrategy);
        Payment payment = paymentManager.makePayment(bill, paymentAmount);

        if (!bill.isBillPaid()) {
            throw new RuntimeException("Payment failed");
        }

        // NOW we can safely remove the reservation from the repo
        reservationManager.remove(bill.getResId());
        return payment;
    }


    public VehicleManager getInventory() {
        return vehicleManager;
    }

    public int getStoreId() {
        return storeId;
    }

}
