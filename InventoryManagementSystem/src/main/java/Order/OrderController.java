package Order;

import Entity.ItemBacklog;
import Entity.Warehouse;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderController {

    List<Order> orderList;
    Map<Integer, List<Order>> userIDVsOrders;

    public OrderController(){
        orderList = new ArrayList<>();
        userIDVsOrders = new HashMap<>();
    }

    public Order createOrder(int orderId,User user,Warehouse warehouse)
    {
        //check inventory stock in inventory
        Map<Integer,Integer> cartMap=user.getUserCart().getCartItems();
        for(Map.Entry<Integer,Integer> cartEntry: cartMap.entrySet())
        {
            int backlogId=cartEntry.getKey();
            int count=cartEntry.getValue();
            int stockCount=warehouse.getInventory().getItemBacklog(backlogId).getItemList().size();
            if(count>stockCount)
            {
                System.out.println("out of stock");
                return null;
            }
        }
        Order order=new Order(orderId,user,warehouse);
        orderList.add(order);

        List<Order> userOrderList=null;
        if(userIDVsOrders.containsKey(user.userId))
        {
            userOrderList=userIDVsOrders.get(user.userId);
            userOrderList.add(order);
        }
        else {
            userOrderList=new ArrayList<>();
        }

        userIDVsOrders.put(user.userId,userOrderList);
        System.out.println("New order created :"+orderId);
        return order;
    }

    public void removeOrder()
    {

    }

    public List<Order> getOrderByCustomerId(int userId){
        return null;
    }

    public Order getOrderByOrderId(int orderId){
        return null;
    }

}
