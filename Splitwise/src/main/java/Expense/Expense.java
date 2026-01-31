package Expense;

import UserP.User;

import java.util.List;

public class Expense {

    String expenseId;
    User userpaid;

    String description;

    double amount;

    ExpenseSplit split;

    List<Split> splitList;

    public Expense(String expenseId, User userpaid, String description, double amount, ExpenseSplit split, List<Split> splitList) {
        this.expenseId = expenseId;
        this.userpaid = userpaid;
        this.description = description;
        this.amount = amount;
        this.split = split;
        this.splitList = splitList;
    }

    public String getExpenseId() {
        return expenseId;
    }

    public User getUserpaid() {
        return userpaid;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public ExpenseSplit getSplit() {
        return split;
    }

    public List<Split> getSplitList() {
        return splitList;
    }
}
