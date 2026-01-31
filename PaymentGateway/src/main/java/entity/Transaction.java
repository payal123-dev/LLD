package entity;

public class Transaction {

    int transactionId;
    int senderUserId;
    int receiverUserId;
    int amount;
    int debitInstrumentId;
    int creditInstrumentId;
    TransactionStatus status;


    public int getTransactionId() {
        return transactionId;
    }

    public int getSenderUserId() {
        return senderUserId;
    }

    public int getReceiverUserId() {
        return receiverUserId;
    }

    public int getAmount() {
        return amount;
    }

    public int getDebitInstrumentId() {
        return debitInstrumentId;
    }

    public int getCreditInstrumentId() {
        return creditInstrumentId;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public void setSenderUserId(int senderUserId) {
        this.senderUserId = senderUserId;
    }

    public void setReceiverUserId(int receiverUserId) {
        this.receiverUserId = receiverUserId;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setDebitInstrumentId(int debitInstrumentId) {
        this.debitInstrumentId = debitInstrumentId;
    }

    public void setCreditInstrumentId(int creditInstrumentId) {
        this.creditInstrumentId = creditInstrumentId;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }
}


