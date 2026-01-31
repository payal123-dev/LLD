package entity;

public class Card extends Instrument{

    String cardNo;
    String cvv;

    public Card(int instrumentID, int userID, InstrumentType instrumentType) {
        super(instrumentID, userID, instrumentType);
    }

    public String getCardNo() {
        return cardNo;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }
}
