package Order;

import java.util.Map;

public class Invoice {

    int totalItemPrice;
    int totalTax;
    int totalFinalPrice;

    public void generateInvoice(Order order)
    {
        Map<Integer,Integer> map=order.productCategoryIdVsCountMap;
        for(Map.Entry<Integer,Integer> entry:map.entrySet())
        {
            int backlogId=entry.getKey();
            int count=entry.getValue();
            int price=order.warehouse.getInventory().getBacklogList().get(0).getPrice();
            totalItemPrice+=price*count;
        }
        totalFinalPrice=totalItemPrice;
        totalTax=0;

        System.out.println("INVOICE total item price: "+totalItemPrice);
        System.out.println("INVOICE total price: "+totalFinalPrice);
        System.out.println("INVOICE total tax: "+totalTax);

    }


}
