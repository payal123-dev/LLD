package Bill;

import Entity.Reservation;

public interface BillingStrategy {

    Bill generateBill(Reservation reservation);
}
