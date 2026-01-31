package Manager;

import javax.xml.crypto.Data;
import java.time.LocalDate;

public class DateInterval {

    LocalDate from;
    LocalDate to;
     public DateInterval(LocalDate from,LocalDate to)
    {
        if (to.isBefore(from)) {
            throw new IllegalArgumentException("End date cannot be before start date");
        }

        this.from=from;
        this.to=to;
    }

    public boolean checkForOverlappingInterval(DateInterval dateInterval)
    {
        return !(this.to.isBefore(dateInterval.from) || this.from.isAfter(dateInterval.to));
    }
}
