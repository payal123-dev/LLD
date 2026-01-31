package org.BookMyShow.Payment;

import org.BookMyShow.enums.PaymentStatus;

import java.util.UUID;

public class ShowPayment {

    private final UUID paymentId;
    private final PaymentStatus status;

    public ShowPayment(PaymentStatus status) {
        this.paymentId = UUID.randomUUID();
        this.status = status;
    }

    public UUID getPaymentId() {
        return paymentId;
    }

    public PaymentStatus getStatus() {
        return status;
    }
}
