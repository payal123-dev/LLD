package Entity;

import java.util.Map;

public class Warehouse {

    int wareHouseId;
    Inventory inventory;
    Address address;

//    public Warehouse(int wareHouseId, Inventory inventory, Address address) {
//        this.wareHouseId = wareHouseId;
//        this.inventory = inventory;
//        this.address = address;
//    }

    //update inventory
    public void removeItemFromInventory(Map<Integer, Integer> productCategoryAndCountMap){

        //it will update the items in the inventory based upon product category.
        inventory.removeItems(productCategoryAndCountMap);


    }

//    public void addItemToInventory(Map<Integer, Integer> productCategoryAndCountMap){
//
//        //it will update the items in the inventory based upon product category.
//       for(Map.Entry<Integer,Integer> entry:productCategoryAndCountMap.entrySet())
//       {
//           int backlogId=entry.getKey();
//           int count=entry.getValue();
//           while(count>0){
//               inventory.addProduct(backlogId);
//               count--;
//           }
//       }
//    }


    public int getWareHouseId() {
        return wareHouseId;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public Address getAddress() {
        return address;
    }

    public void setWareHouseId(int wareHouseId) {
        this.wareHouseId = wareHouseId;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
