package WarehouseStrategy;

import Entity.Warehouse;

import java.util.List;

public class NearestSelectionStrategy implements WarehouseSelectionStrategy{
    @Override
    public Warehouse selectionWarehouse(List<Warehouse> warehouseList) {
        return warehouseList.get(0);
    }
}
