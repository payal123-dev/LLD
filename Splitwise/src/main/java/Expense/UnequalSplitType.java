package Expense;

import java.util.List;

public class UnequalSplitType implements ExpenseSplit {
    @Override
    public void validateSplitRequest(List<Split> splitList, double totalAmount) throws Exception {
        if(splitList.isEmpty())
        {
            System.out.println("Split list is empty");
            return;
        }
        double splitContribution=0;
        for(Split split:splitList)
        {
            splitContribution+=split.getAmount();
        }

        if(splitContribution!=totalAmount)
            throw new Exception("Invalid split logic");
    }
}
