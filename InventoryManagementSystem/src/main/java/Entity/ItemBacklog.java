package Entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemBacklog {

    int itemBacklogId;
    String name;
    List<Item> itemList;
    int price;

    public ItemBacklog(int itemBacklogId, String name,int price) {
        this.itemBacklogId = itemBacklogId;
        this.name = name;
        this.price = price;
        this.itemList = new ArrayList<>();
    }

    public int getItemBacklogId() {
        return itemBacklogId;
    }

    public String getName() {
        return name;
    }
    public void addItem(Item item)
    {
        itemList.add(item);
    }
    public void removeItem(int count)
    {
        for(int i=1;i<=count;i++)
        {
            itemList.remove(0);
        }
    }

    public List<Item> getItemList() {
        return itemList;
    }

    public int getPrice() {
        return price;
    }




}