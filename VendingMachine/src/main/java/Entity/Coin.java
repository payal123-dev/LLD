package Entity;

import java.util.HashMap;
import java.util.Map;

public enum Coin {
    PENNY(5),
    NICKEL(10),
    QUARTER(15);

    private static final Map<Integer, Coin> MAP = new HashMap<>();

    static {
        for (Coin s : values()) {
            MAP.put(s.value, s);
        }
    }

    int value;

    Coin(int i) {
        this.value=i;
    }

    public int getValue() {
        return value;
    }

    public static Coin fromCode(int code) {
        return MAP.get(code); // may return null
    }
}
