package Controller;

import Service.TransactionService;
import entity.Transaction;
import entity.TransactionDO;

import java.util.List;

public class TransactionController {

    TransactionService transactionService;

    public TransactionController() {
        this.transactionService = new TransactionService();
    }

    public TransactionDO makePayment(TransactionDO txnDO) {
        return transactionService.makePayment(txnDO);
    }

    public List<Transaction> getTransactionHistory(int userID) {
        return transactionService.getTransactionHistory(userID);
    }

}
