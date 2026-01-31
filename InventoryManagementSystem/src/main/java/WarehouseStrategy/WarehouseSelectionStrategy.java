package WarehouseStrategy;

import Entity.Warehouse;

import java.util.List;

public interface WarehouseSelectionStrategy {

    Warehouse selectionWarehouse(List<Warehouse> warehouseList);
}
