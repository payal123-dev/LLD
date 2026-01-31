package Service;

import Controller.InstrumentController;
import entity.InstrumentDO;
import entity.Transaction;
import entity.TransactionDO;
import entity.TransactionStatus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TransactionService {

    public static Map<Integer, List<Transaction>> userTransactionMap=new HashMap<>();
    InstrumentController instrumentController;
    Processor processor;


    public TransactionService() {
        this.instrumentController = new InstrumentController();
        this.processor=new Processor();
    }

    public List<Transaction> getTransactionHistory(int userID) {
        return userTransactionMap.get(userID);
    }


    public TransactionDO makePayment(TransactionDO transactionDo)
    {
        //validate details
       InstrumentDO senderInstrument= instrumentController.getInstrumentByID(transactionDo.getSenderId(),transactionDo.getDebitInstrumentId());
       InstrumentDO receiverInstrument= instrumentController.getInstrumentByID(transactionDo.getReceiverId(),transactionDo.getCreditInstrumentId());

       processor.processPayment(senderInstrument,receiverInstrument);

        //based on processor response, we will set the status. for now har coding it to SUCCESS
        Transaction txn = new Transaction();
        txn.setAmount(transactionDo.getAmount());
        txn.setTransactionId(transactionDo.getTxnID());
        txn.setSenderUserId(transactionDo.getSenderId());
        txn.setReceiverUserId(transactionDo.getReceiverId());
        txn.setDebitInstrumentId(transactionDo.getDebitInstrumentId());
        txn.setCreditInstrumentId(transactionDo.getCreditInstrumentId());
        txn.setStatus(TransactionStatus.SUCCESS);

        int senderId=transactionDo.getSenderId();
        List<Transaction> transactionList=userTransactionMap.get(senderId);
        if(transactionList==null){
            transactionList=new ArrayList<>();
        }
        transactionList.add(txn);
        userTransactionMap.put(senderId,transactionList);

        List<Transaction> receiverTxnLists = userTransactionMap.get(transactionDo.getReceiverId());

        if (receiverTxnLists == null) {
            receiverTxnLists = new ArrayList<>();
            userTransactionMap.put(transactionDo.getReceiverId(), receiverTxnLists);
        }
        receiverTxnLists.add(txn);

        transactionDo.setTxnID(txn.getTransactionId());
        transactionDo.setStatus(txn.getStatus());
        return transactionDo;


    }
}
