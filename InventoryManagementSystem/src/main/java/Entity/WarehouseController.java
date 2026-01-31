package Entity;

import Entity.Warehouse;
import WarehouseStrategy.WarehouseSelectionStrategy;

import java.util.List;

public class WarehouseController {

    List<Warehouse> warehouseList;
    WarehouseSelectionStrategy warehouseSelectionStrategy;

    public WarehouseController(List<Warehouse> warehouseList, WarehouseSelectionStrategy warehouseSelectionStrategy) {
        this.warehouseList = warehouseList;
        this.warehouseSelectionStrategy = warehouseSelectionStrategy;
    }

    public void addWarehouse(Warehouse warehouse)
    {
        warehouseList.add(warehouse);
    }

    public void removeWarehouse(Warehouse warehouse)
    {
        warehouseList.remove(warehouse);
    }

    public Warehouse selectWareHouse(WarehouseSelectionStrategy warehouseSelectionStrategy)
    {
        this.warehouseSelectionStrategy=warehouseSelectionStrategy;
        return  warehouseSelectionStrategy.selectionWarehouse(warehouseList);
    }
}

