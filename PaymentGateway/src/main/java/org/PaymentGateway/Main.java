package org.PaymentGateway;

import Controller.InstrumentController;
import Controller.TransactionController;
import Controller.UserController;
import Service.UserService;
import entity.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("\nLLD Code - Payment Gateway\n");

        InstrumentController instrumentController = new InstrumentController();
        UserController userController = new UserController();
        TransactionController transactionController = new TransactionController();

        // Add USER1
        UserDO user1 = new UserDO();
        user1.setName("Alice");
        user1.setMail("alice@conceptandcoding.com");
        UserDO user1Details = userController.addUser(user1);

        UserDO user2 = new UserDO();
        user2.setName("Bob");
        user2.setMail("bob@conceptandcoding.com");
        UserDO user2Details = userController.addUser(user2);


        // Add Bank to User1
        InstrumentDO bankInstrumentDO = new InstrumentDO();
        bankInstrumentDO.setBankAccountNumber("234324234324324");
        bankInstrumentDO.setInstrumentType(InstrumentType.BANK);
        bankInstrumentDO.setUserID(user1Details.getId());
        bankInstrumentDO.setIfsc("ER3223E");
        InstrumentDO user1BankInstrument = instrumentController.addInstrument(bankInstrumentDO);
        System.out.println("Bank Instrument created for User1: " + user1BankInstrument.getInstrumentID());

        // Add Card to User2
        InstrumentDO cardInstrumentDO = new InstrumentDO();
        cardInstrumentDO.setCardNumber("1230099");
        cardInstrumentDO.setInstrumentType(InstrumentType.CARD);
        cardInstrumentDO.setCvvNumber("0000");
        cardInstrumentDO.setUserID(user2Details.getId());
        InstrumentDO user2CardInstrument = instrumentController.addInstrument(cardInstrumentDO);
        System.out.println("Card Instrument created for User2: " + user2CardInstrument.getInstrumentID());

        TransactionDO transactionDO = new TransactionDO();
        transactionDO.setTxnID(101);
        transactionDO.setAmount(500);
        transactionDO.setSenderId(user1Details.getId());
        transactionDO.setReceiverId(user2Details.getId());
        transactionDO.setDebitInstrumentId(user1BankInstrument.getInstrumentID());
        transactionDO.setCreditInstrumentId(user2CardInstrument.getInstrumentID());
        transactionController.makePayment(transactionDO);

        List<InstrumentDO> user1Instruments = instrumentController.getInstrumnetByUserId(user1Details.getId());
        for (InstrumentDO instrumentDO : user1Instruments) {
            System.out.println("\nUser1 Name: " + user1Details.getName() +
                    "; UserID: " + instrumentDO.getUserID() +
                    "; InstrumentID: " + instrumentDO.getInstrumentID() +
                    "; InstrumentType: " + instrumentDO.getInstrumentType().name());
        }

        // Get all instruments of USER2
        List<InstrumentDO> user2Instruments = instrumentController.getInstrumnetByUserId(user2Details.getId());
        for (InstrumentDO instrumentDO : user2Instruments) {
            System.out.println("User2 Name: " + user2Details.getName() +
                    "; UserID: " + instrumentDO.getUserID() +
                    "; InstrumentID: " + instrumentDO.getInstrumentID() +
                    "; InstrumentType: " + instrumentDO.getInstrumentType().name());
        }


        // Get transaction history of USER1
        List<Transaction> user1TransactionList = transactionController.getTransactionHistory(user1Details.getId());
        for (Transaction txn : user1TransactionList) {
            System.out.println("\nUser1 txnID: " + txn.getTransactionId() +
                    "; Amount: " + txn.getAmount() +
                    "; Sender: " + txn.getSenderUserId() +
                    "; Receiver: " + txn.getReceiverUserId());
        }

        // Get transaction history of USER2
        List<Transaction> user2TransactionList = transactionController.getTransactionHistory(user2Details.getId());
        for (Transaction txn : user2TransactionList) {
            System.out.println("User2 txnID: " + txn.getTransactionId() +
                    "; Amount: " + txn.getAmount() +
                    "; Sender: " + txn.getSenderUserId() +
                    "; Receiver: " + txn.getReceiverUserId());
        }


    }
}