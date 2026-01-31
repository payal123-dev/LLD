package entity;

public class Bank extends Instrument{

    String bankAccountNo;
    String ifscCode;


    public Bank(int instrumentID, int userID, InstrumentType instrumentType) {
        super(instrumentID, userID, instrumentType);
    }

    public String getBankAccountNo() {
        return bankAccountNo;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setBankAccountNo(String bankAccountNo) {
        this.bankAccountNo = bankAccountNo;
    }

    public void setIfscCode(String ifscCode) {
        this.ifscCode = ifscCode;
    }
}


