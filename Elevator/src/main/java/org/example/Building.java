package org.example;

import Dispatcher.ExternalDispatcher;

import java.util.ArrayList;
import java.util.List;

public class Building {
    List<Floor> floorList=new ArrayList<>();
    public Building(int totalFloors, ExternalDispatcher externalDispatcher) {
        for(int i=1;i<=totalFloors;i++)
        {
            floorList.add(new Floor(i,externalDispatcher));
        }
    }

    public Floor getFloor(int floor)
    {
        return floorList.get(floor-1);
    }
}
