package Service;

import entity.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CardService extends InstrumentService {
    @Override
    public InstrumentDO addInstrument(InstrumentDO instrumentDO) {
        int instrumentId= new Random().nextInt(100 - 10) + 10;
        Card card=new Card(instrumentId,instrumentDO.getUserID(),instrumentDO.getInstrumentType());
        card.setCardNo(instrumentDO.getCardNumber());
        card.setCvv(instrumentDO.getCvvNumber());
        List<Instrument> list=userInstrumentmap.get(instrumentDO.getUserID());
        if(list==null)
            list=new ArrayList<>();
        list.add(card);
        userInstrumentmap.put(instrumentDO.getUserID(),list);
        return mapBankInstrumentToInstrumentDO(card);
    }

    @Override
    public List<InstrumentDO> getInstrumentsByUserId(int userId) {
        List<InstrumentDO> instList=new ArrayList<>();
        List<Instrument> instUserList=userInstrumentmap.get(userId);
        for(Instrument instrument:instUserList)
        {
            if(instrument.getInstrumentType()== InstrumentType.CARD)
                instList.add(mapBankInstrumentToInstrumentDO((Card)instrument));
        }
        return instList;
    }


    private InstrumentDO mapBankInstrumentToInstrumentDO(Card cardInstrument) {
        InstrumentDO instrumentDOObj = new InstrumentDO();
        instrumentDOObj.setInstrumentType(cardInstrument.getInstrumentType());
        instrumentDOObj.setInstrumentID(cardInstrument.getInstrumentId());
        instrumentDOObj.setCardNumber(cardInstrument.getCardNo());
        instrumentDOObj.setCvvNumber(cardInstrument.getCvv());
        instrumentDOObj.setUserID(cardInstrument.getUserId());
        return instrumentDOObj;
    }

}
