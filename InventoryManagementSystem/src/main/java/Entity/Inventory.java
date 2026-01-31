package Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Inventory {

    List<ItemBacklog> backlogList;
    public Inventory() {
        this.backlogList = new ArrayList<>();
    }
    public void addBacklog(int backlogId,String name,int price)
    {
        ItemBacklog itemBacklog=new ItemBacklog(backlogId,name,price);
        backlogList.add(itemBacklog);
    }
    public void addProduct(int itemBacklogId,Item item)
    {
        ItemBacklog itemBacklog=null;
        for(ItemBacklog backlog:backlogList)
        {
            if(backlog.itemBacklogId==itemBacklogId)
                itemBacklog=backlog;
        }

        if(itemBacklog!=null)
            itemBacklog.addItem(item);
    }

    public void removeItems(Map<Integer, Integer> productCategoryAndCountMap)
    {
        ItemBacklog itemBacklog=null;
        for(Map.Entry<Integer,Integer> entry:productCategoryAndCountMap.entrySet())
        {
            int backlogId=entry.getKey();
            itemBacklog=backlogList.stream().filter(b->b.itemBacklogId==backlogId).findFirst().orElseThrow(() -> new RuntimeException("Backlog not found"));
            itemBacklog.removeItem(entry.getValue());
        }

        System.out.println("order items deducted from the cart");
    }

    public List<ItemBacklog> getBacklogList() {
        return backlogList;
    }

    public ItemBacklog getItemBacklog(int backlogId)
    {
        return backlogList.stream().filter(b->b.itemBacklogId==backlogId).findFirst().get();
    }

    public void printInventory()
    {
        for(ItemBacklog itemBacklog:backlogList)
        {
            System.out.printf(
                    "ItembacklogId : %d name : %s Quantity : %d%n",
                    itemBacklog.itemBacklogId,
                    itemBacklog.name,
                    itemBacklog.itemList.size()
            );
        }
    }
}
