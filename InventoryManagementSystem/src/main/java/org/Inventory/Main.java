package org.Inventory;

import Entity.*;
import Order.User;
import Order.Order;
import WarehouseStrategy.NearestSelectionStrategy;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Main mainObj = new Main();

        List<Warehouse> warehouseList = new ArrayList<>();
        warehouseList.add(mainObj.addWarehouseAndItsInventory());

        List<User> userList = new ArrayList<>();
        userList.add(mainObj.createUser());

        InventorySystem inventorySystem = new InventorySystem(warehouseList,userList);
        mainObj.runDeliveryFlow(inventorySystem,userList.get(0).userId);
    }

    private Warehouse addWarehouseAndItsInventory(){

        Warehouse warehouse = new Warehouse();

        Inventory inventory = new Inventory();

        inventory.addBacklog(0001, "Peppsii Large Cold Drink" , 100);
        inventory.addBacklog(0004, "Doovee small Soap" , 50);

        //CREATE 3 Products

        Item product1 = new Item(1,"Pepsii");

        Item product2 = new Item(2,"Pepsii");

        Item product3 = new Item(1,"Dove");


        inventory.addProduct( 0001,product1);
        inventory.addProduct( 0001,product2);
        inventory.addProduct(0004, product3);

        warehouse.setInventory(inventory);
        return warehouse;
    }

    private User createUser(){
        User user = new User(1,"AA",new Address(230011, "city", "state"));
        return user;
    }

    private void runDeliveryFlow(InventorySystem inventorySystem,int userId)
    {
        User user=inventorySystem.getUser(userId);
        Warehouse warehouse=inventorySystem.getWarehouse(new NearestSelectionStrategy());
        Inventory inventory=inventorySystem.getInventory(warehouse);

        ItemBacklog itemCatalog = null;
        for(ItemBacklog itemBacklogWanted : inventory.getBacklogList()){

            if(itemBacklogWanted.getName().equals("Peppsii Large Cold Drink")){
                itemCatalog = itemBacklogWanted;
            }
        }

        inventorySystem.addProductToCart(user,itemCatalog,2);
        Order order = inventorySystem.placeOrder(1,user, warehouse);
        if(order!=null)
            inventorySystem.checkout(order);
        inventory.printInventory();

    }




}