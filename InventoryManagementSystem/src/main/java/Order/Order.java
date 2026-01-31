package Order;

import Payment.Payment;
import Payment.PaymentMode;
import Payment.UPIPaymentMode;
import Entity.Address;
import Entity.Warehouse;

import java.util.Map;

public class Order {
    int orderId;
    User user;
    Address deliveryAddress;
    Map<Integer, Integer> productCategoryIdVsCountMap;
    Invoice invoice;
    Payment payment;
    OrderStatus orderStatus;
    Warehouse warehouse;

    public Order(int orderId, User user, Warehouse warehouse) {
        this.orderId = orderId;
        this.user = user;
        this.warehouse = warehouse;
        this.orderStatus=OrderStatus.NEW;
        this.deliveryAddress=user.address;
        this.productCategoryIdVsCountMap=user.cartDetails.productCategoryIdVsCountMap;
    }

    // place order
    public void checkout()
    {
        boolean isPaymentSuccess = makePayment(new UPIPaymentMode());
        if(isPaymentSuccess)
        {
            user.getUserCart().emptyCart();
            warehouse.removeItemFromInventory(productCategoryIdVsCountMap);
            orderStatus=OrderStatus.PAID;
            System.out.println("Order placed and payment done");
        }
        else {
            orderStatus=OrderStatus.CANCELLED;
            System.out.println("Order cancelled");
        }

    }

    private boolean makePayment(PaymentMode paymentMode) {
        payment = new Payment(paymentMode);
        return payment.makePayment();

    }

    public void generateOrderInvoice(){
        invoice.generateInvoice(this);
    }




}
