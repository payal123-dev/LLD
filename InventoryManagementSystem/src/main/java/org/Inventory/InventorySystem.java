package org.Inventory;

import Entity.Inventory;
import Entity.ItemBacklog;
import Entity.Warehouse;
import Entity.WarehouseController;
import Order.Cart;
import Order.Order;
import Order.OrderController;
import Order.User;
import Order.UserController;
import WarehouseStrategy.WarehouseSelectionStrategy;

import java.util.List;

public class InventorySystem {

    WarehouseController warehouseController;
    UserController userController;
    OrderController orderController;

    public InventorySystem(List<Warehouse> warehouseList, List<User> userList) {
        this.warehouseController = new WarehouseController(warehouseList,null);
        this.userController = new UserController(userList);
        this.orderController =new OrderController();
    }

    public User getUser(int userId){
        return userController.getUser(userId);
    }

    //get warehouse
    public Warehouse getWarehouse(WarehouseSelectionStrategy warehouseSelectionStrategy){
        return warehouseController.selectWareHouse(warehouseSelectionStrategy);

    }

    //get inventory
    public Inventory getInventory(Warehouse warehouse){
        return warehouse.getInventory();
    }

    //add product to cart
    public void addProductToCart(User user, ItemBacklog itemBacklog, int count){
        Cart cart = user.getUserCart();
        cart.addItemInCart(itemBacklog.getItemBacklogId(), count);
    }

    //place order
    public Order placeOrder(int orderId,User user, Warehouse warehouse){
        return orderController.createOrder(orderId,user,warehouse);
    }

    public void checkout(Order order){
        order.checkout();
    }


}
