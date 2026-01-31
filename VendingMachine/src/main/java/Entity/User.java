package Entity;

public class User {

    int userId;
    String userName;
    double amountPaid;

    public User(int userId, String userName) {
        this.userId = userId;
        this.userName = userName;
        this.amountPaid=0;
    }

    public int getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }
}
