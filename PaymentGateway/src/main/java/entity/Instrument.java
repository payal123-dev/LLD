package entity;

public abstract class Instrument {

    int instrumentId;
    InstrumentType instrumentType;
    int userId;
    public Instrument(int instrumentID, int userID, InstrumentType instrumentType) {
        this.instrumentId = instrumentID;
        this.userId = userID;
        this.instrumentType = instrumentType;
    }

    public int getInstrumentId() {
        return instrumentId;
    }

    public InstrumentType getInstrumentType() {
        return instrumentType;
    }

    public int getUserId() {
        return userId;
    }
}
