package Service;

import entity.Bank;
import entity.Instrument;
import entity.InstrumentDO;
import entity.InstrumentType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class BankService extends InstrumentService{

    public BankService() {
        super();
    }

    @Override
    public InstrumentDO addInstrument(InstrumentDO instrumentDO) {
        int instrumentId= new Random().nextInt(100 - 10) + 10;
        Bank bank=new Bank(instrumentId,instrumentDO.getUserID(),instrumentDO.getInstrumentType());
        bank.setBankAccountNo(instrumentDO.getBankAccountNumber());
        bank.setIfscCode(instrumentDO.getIfsc());

        List<Instrument> list=userInstrumentmap.get(instrumentDO.getUserID());
        if(list==null)
            list=new ArrayList<>();
        list.add(bank);
        userInstrumentmap.put(instrumentDO.getUserID(),list);
        return mapBankInstrumentToInstrumentDO(bank);
    }

    @Override
    public List<InstrumentDO> getInstrumentsByUserId(int userId) {
        List<InstrumentDO> instList=new ArrayList<>();
        List<Instrument> instUserList=userInstrumentmap.get(userId);
        for(Instrument instrument:instUserList)
        {
            if(instrument.getInstrumentType()==InstrumentType.BANK)
                instList.add(mapBankInstrumentToInstrumentDO((Bank)instrument));
        }
        return instList;
    }

    public InstrumentDO mapBankInstrumentToInstrumentDO(Bank bankInstrument) {
        InstrumentDO instrumentDOObj = new InstrumentDO();
        instrumentDOObj.setInstrumentType(bankInstrument.getInstrumentType());
        instrumentDOObj.setInstrumentID(bankInstrument.getInstrumentId());
        instrumentDOObj.setBankAccountNumber(bankInstrument.getBankAccountNo());
        instrumentDOObj.setIfsc(bankInstrument.getIfscCode());
        instrumentDOObj.setUserID(bankInstrument.getUserId());
        return instrumentDOObj;
    }

}
