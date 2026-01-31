package Expense;

import Balance.BalanceSheetController;
import UserP.User;

import java.util.List;

public class ExpenseController {

    BalanceSheetController balanceSheetController;

    public ExpenseController() {
        balanceSheetController = new BalanceSheetController();
    }


    public Expense addExpense(String expenseId, String expsenseDescription, User userPaid, double totalAmount, ExpenseSplitType expenseSplitType, List<Split> splitList) throws Exception {
        ExpenseSplit expenseSplit=ExpenseSplitFactory.getExpenseSplitType(expenseSplitType);
        expenseSplit.validateSplitRequest(splitList,totalAmount);
        Expense expense=new Expense(expenseId,userPaid,expsenseDescription,totalAmount,expenseSplit,splitList);
        balanceSheetController.updateUserBalanceSheet(userPaid,splitList,totalAmount);
        return expense;
       
    }
}
