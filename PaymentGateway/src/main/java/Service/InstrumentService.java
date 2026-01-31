package Service;

import entity.Instrument;
import entity.InstrumentDO;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class InstrumentService {

    static Map<Integer, List<Instrument>> userInstrumentmap=new HashMap<>();
    public InstrumentService() {
    }
    public abstract InstrumentDO addInstrument(InstrumentDO instrumentDO);
    public abstract List<InstrumentDO> getInstrumentsByUserId(int userId);

    public Map<Integer, List<Instrument>> getUserInstrumentmap() {
        return userInstrumentmap;
    }
}
