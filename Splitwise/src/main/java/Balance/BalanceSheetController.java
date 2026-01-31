package Balance;

import Expense.Split;
import UserP.User;

import java.util.List;
import java.util.Map;

public class BalanceSheetController {


    public void updateUserBalanceSheet(User userPaid, List<Split> splitList, double totalAmount) {
        UserExpenseBalanceSheet userExpenseBalanceSheet = userPaid.getUserExpenseBalanceSheet();
        userExpenseBalanceSheet.totalPayment += totalAmount;
        for (Split split : splitList) {
            User splitUser = split.getOwe();
            UserExpenseBalanceSheet splitUserBalanceSheet = splitUser.getUserExpenseBalanceSheet();
            double splitApomunt = split.getAmount();
            if (splitUser.getUserId() != userPaid.getUserId()) {

                splitUserBalanceSheet.setTotalYouOwe(splitUserBalanceSheet.getTotalYouOwe() + splitApomunt);
                splitUserBalanceSheet.setTotalYourExpense(splitUserBalanceSheet.getTotalYourExpense()+splitApomunt);

                Map<String, Balance> userBalanceMap = splitUserBalanceSheet.getUserVsBalance();
                Balance balance = null;
                if (userBalanceMap.containsKey(userPaid.getUserId())) {
                    balance = userBalanceMap.get(userPaid.getUserId());
                } else {
                    balance = new Balance();
                    userBalanceMap.put(userPaid.getUserId(), balance);
                }
                balance.setAmountOwe(balance.getAmountOwe() + splitApomunt);

                // upating userPaid balance sheet
                userExpenseBalanceSheet.setTotalYouGetBack(userExpenseBalanceSheet.getTotalYouGetBack() + splitApomunt);
                Map<String, Balance> userPaidBalMap = userExpenseBalanceSheet.getUserVsBalance();

                Balance balanceUserPaid = null;
                if (userPaidBalMap.containsKey(splitUser.getUserId())) {
                    balanceUserPaid = userPaidBalMap.get(splitUser.getUserId());
                } else {
                    balanceUserPaid = new Balance();
                    userPaidBalMap.put(splitUser.getUserId(), balanceUserPaid);
                }
                balanceUserPaid.setAmountGetBack(balanceUserPaid.getAmountGetBack() + splitApomunt);
            } else {
                userExpenseBalanceSheet.setTotalYourExpense(userExpenseBalanceSheet.getTotalYourExpense() + splitApomunt);
            }
        }
    }

    public void showBalanceSheetOfUser(User user) {

        System.out.println("---------------------------------------");

        System.out.println("Balance sheet of user : " + user.getUserId());

        UserExpenseBalanceSheet userExpenseBalanceSheet = user.getUserExpenseBalanceSheet();

        System.out.println("TotalYourExpense: " + userExpenseBalanceSheet.getTotalYourExpense());
        System.out.println("TotalGetBack: " + userExpenseBalanceSheet.getTotalYouGetBack());
        System.out.println("TotalYourOwe: " + userExpenseBalanceSheet.getTotalYouOwe());
        System.out.println("TotalPaymnetMade: " + userExpenseBalanceSheet.getTotalPayment());
        for (Map.Entry<String, Balance> entry : userExpenseBalanceSheet.getUserVsBalance().entrySet()) {

            String userID = entry.getKey();
            Balance balance = entry.getValue();

            System.out.println("userID:" + userID + " YouGetBack:" + balance.getAmountGetBack() + " YouOwe:" + balance.getAmountOwe());
        }

        System.out.println("---------------------------------------");

    }


}
