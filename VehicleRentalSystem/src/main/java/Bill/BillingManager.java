package Bill;

import Entity.Reservation;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class BillingManager {
    ConcurrentHashMap<Integer,Bill> billMap;
    private  BillingStrategy billingStrategy;

    public BillingManager(BillingStrategy billingStrategy) {
        this.billingStrategy = billingStrategy;
        this.billMap=new ConcurrentHashMap<Integer, Bill>();
    }


    public Bill createBill(Reservation reservation)
    {
        Bill bill = billingStrategy.generateBill(reservation);
        billMap.put(bill.billId,bill);
        return bill;
    }

    public Optional<Bill> getBill(int billId) {
        return Optional.ofNullable(billMap.get(billId));
    }


    public void setBillingStrategy(BillingStrategy billingStrategy) {
         this.billingStrategy=billingStrategy;
    }
}
