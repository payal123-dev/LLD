package Expense;

import java.util.List;

public class EqualSplitType implements ExpenseSplit {
    @Override
    public void validateSplitRequest(List<Split> splitList, double totalAmount) throws Exception {
        if(splitList.isEmpty())
        {
            System.out.println("Split list is empty");
            return;
        }
        double splitContribution=totalAmount/splitList.size();
        for(Split split:splitList)
        {
            if(split.getAmount()!=splitContribution)
                throw new Exception("Invalid split logic");
        }
    }
}
