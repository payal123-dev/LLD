package Controller;

import Service.InstrumentService;
import Service.InstrumentServiceFactory;
import entity.InstrumentDO;
import entity.InstrumentType;

import java.util.List;

public class InstrumentController {

    InstrumentServiceFactory instrumentServiceFactory;

    public InstrumentController() {
        this.instrumentServiceFactory = new InstrumentServiceFactory();
    }

    public InstrumentDO addInstrument(InstrumentDO instrumentDO)
   {
      InstrumentService instrumentService= instrumentServiceFactory.getInstrumentService(instrumentDO.getInstrumentType());
      return instrumentService.addInstrument(instrumentDO);
   }


   public List<InstrumentDO> getInstrumnetByUserId(int userId)
   {
       InstrumentService bankInstrumentController = instrumentServiceFactory.
               getInstrumentService(InstrumentType.BANK);
       InstrumentService cardInstrumentController = instrumentServiceFactory.
               getInstrumentService(InstrumentType.CARD);
       List<InstrumentDO> instrumentDOList = bankInstrumentController.getInstrumentsByUserId(userId);
       instrumentDOList.addAll(cardInstrumentController.getInstrumentsByUserId(userId));
       return instrumentDOList;

   }

    public InstrumentDO getInstrumentByID(int userID, int instrumentID) {
        List<InstrumentDO> instrumentDOList = getInstrumnetByUserId(userID);

        for (InstrumentDO instrumentDO : instrumentDOList) {
            if (instrumentDO.getInstrumentID() == instrumentID) {
                return instrumentDO;
            }
        }
        return null;
    }




}

