package Expense;

public class ExpenseSplitFactory {

    public static ExpenseSplit getExpenseSplitType(ExpenseSplitType expenseSplitType)
    {
        switch (expenseSplitType)
        {
            case EQUAL:
                return new EqualSplitType();
            case UNEQUAL:
                return new UnequalSplitType();
        }

        return null;
    }
}
