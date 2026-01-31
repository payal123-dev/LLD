package Group;

import Expense.Expense;
import Expense.ExpenseController;
import UserP.User;

import java.util.ArrayList;
import java.util.List;
import Expense.Split;
import Expense.ExpenseSplitType;

public class Group {

    String groupId;
    String groupName;
    List<User> groupMembers;
    ExpenseController expenseController;

    List<Expense> expenseList;

    Group() {
        groupMembers = new ArrayList<>();
        expenseList = new ArrayList<>();
        expenseController = new ExpenseController();
    }

    //add member to group
    public void addMember(User member) {
        groupMembers.add(member);
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public Expense addExpense(String expenseId, String description, double expenseAmount,
                                 List<Split> splitDetails, ExpenseSplitType splitType, User paidByUser) throws Exception {

        Expense expense = expenseController.addExpense(expenseId,description,paidByUser,expenseAmount,splitType,splitDetails);
        expenseList.add(expense);
        return expense;
    }






}
