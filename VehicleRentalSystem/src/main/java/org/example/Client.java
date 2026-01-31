package org.example;

import Bill.Bill;
import Bill.DailyBillingStrategy;
import Payment.UpiPaymentStrategy;
import Entity.Reservation;
import Entity.User;
import Entity.Vehicle;
import Payment.Payment;
import enums.ReservationType;
import enums.VehicleType;

import java.time.LocalDate;

public class Client {
    public static void main(String[] args) throws Exception {

        System.out.println("\n===== LLD: Car Rental System Demo =====");

        VehicleRentalSystem rentalSystem = new VehicleRentalSystem();
        Location store1Location = new Location(
                45,
                "Area1",
                "City1",
                "State1",
                "India",
                12345
        );
        Store store1 = new Store(1001, store1Location);
        rentalSystem.addStore(store1);

        User user1 = new User(801, "SJ", "DL2022GDG556690");
        User user2 = new User(802, "DJ", "DL2017DHW9090765231");
        rentalSystem.addUser(user1);
        rentalSystem.addUser(user2);

        Vehicle v1 = new Vehicle(1234, 1, VehicleType.FOUR_WHEELER);
        v1.setDailyCost(1100);

        Vehicle v2 = new Vehicle(5678, 2, VehicleType.FOUR_WHEELER);
        v2.setDailyCost(1400);

        store1.getInventory().addVehicle(v1);
        store1.getInventory().addVehicle(v2);

        Store selectedStore =rentalSystem.getStore(1001);
        LocalDate fromDate = LocalDate.of(2025, 12, 5);
        LocalDate toDate   = LocalDate.of(2025, 12, 7);

        System.out.println("\nAvailable vehicles from " + fromDate + " to " + toDate + ":");
        for(Vehicle v: selectedStore.getVehicles(VehicleType.FOUR_WHEELER, fromDate, toDate))
        {
            System.out.println(" - " + v.getVehicleId() + ": " + v.getVehicleType());
        }

        System.out.println("\nCreating reservation...");

        Reservation reservation =
                selectedStore.createReservation(
                        1,                // vehicle ID
                        user1,
                        fromDate,
                        toDate,
                        ReservationType.DAILY
                );

        System.out.println("Reservation created with ID: " + reservation.getReservationId());

        System.out.println("\nStarting trip...");
        selectedStore.startTrip(reservation.getReservationId());

        System.out.println("Submitting vehicle...");
        selectedStore.submitVehicle(reservation.getReservationId());

        System.out.println("\nGenerating bill...");
        Bill bill = selectedStore.generateBill(reservation.getReservationId(),
                new DailyBillingStrategy(selectedStore.getInventory()));

        System.out.println("Bill ID: " + bill.getBillId());
        System.out.println("Bill Amount: " + bill.getTotalAmount());

        System.out.println("\nProcessing Payment...");

        Payment payment = selectedStore.makePayment(bill, new UpiPaymentStrategy(), bill.getTotalAmount());

        System.out.println("\n===== PAYMENT RECEIPT =====");
        System.out.println("Payment ID: " + payment.getPaymentId());
        System.out.println("Paid Amount: " + payment.getAmountPaid());
        System.out.println("Payment Mode: " + payment.getPaymentMode());
        System.out.println("Payment Date: " + payment.getPaymentDate());
        System.out.println("============================");





    }
}