package Order;

import Entity.Inventory;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    Map<Integer, Integer> productCategoryIdVsCountMap;

    Cart(){
        productCategoryIdVsCountMap = new HashMap<>();
    }

    public void addItemInCart(int backlogId,int count)
    {
        productCategoryIdVsCountMap.put(backlogId,productCategoryIdVsCountMap.getOrDefault(backlogId,0)+count);
    }

    public void removeItemCart(int backlogId,int count)
    {
        if (productCategoryIdVsCountMap.containsKey(backlogId))
        {
            int noOfItemsInCart = productCategoryIdVsCountMap.get(backlogId);
            if (count - noOfItemsInCart == 0) {
                productCategoryIdVsCountMap.remove(backlogId);
            } else {
                productCategoryIdVsCountMap.put(backlogId, noOfItemsInCart - count);
            }
        }

    }
    public void emptyCart()
    {
        productCategoryIdVsCountMap=new HashMap<>();
    }

    public  Map<Integer, Integer> getCartItems(){

        return productCategoryIdVsCountMap;
    }


}
