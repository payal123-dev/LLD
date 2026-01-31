package org.BookMyShow.Entity;

import java.util.List;

public class Theatre {

    private final int theatreId;
    private final String theatreName;
    private final Location location;
    private final List<Screen> screensList;

    public Theatre(int theatreId, String theatreName, Location location, List<Screen> screensList) {
        this.theatreId = theatreId;
        this.theatreName = theatreName;
        this.location = location;
        this.screensList = screensList;
    }

    public int getTheatreId() {
        return theatreId;
    }

    public String getTheatreName() {
        return theatreName;
    }

    public Location getLocation() {
        return location;
    }

    public List<Screen> getScreensList() {
        return screensList;
    }


}
