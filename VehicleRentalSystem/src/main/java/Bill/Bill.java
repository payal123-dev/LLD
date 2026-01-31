package Bill;

public class Bill {

    int billId;
    int resId;
    boolean  billPaid;
    double totalAmount;

    public Bill(int billId, int resId ,double totalAmount) {
        this.billId = billId;
        this.resId = resId;
        this.billPaid = false;
        this.totalAmount = totalAmount;
    }

    public int getBillId() {
        return billId;
    }

    public int getResId() {
        return resId;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void setBillPaid(boolean b) {
        billPaid=b;
    }

    public boolean isBillPaid() {
        return billPaid;
    }

    public double getTotalAmount() {
        return totalAmount;
    }
}
