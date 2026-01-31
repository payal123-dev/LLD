package Expense;

import UserP.User;

import java.util.List;

public class Split {
    User owe;
    int amount;

    public Split(User owe, int amount) {
        this.owe = owe;
        this.amount = amount;
    }

    public User getOwe() {
        return owe;
    }

    public int getAmount() {
        return amount;
    }


}
