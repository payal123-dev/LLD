package InventoryState;

import org.VendingMachine.VendingMachine;

import java.util.Map;

public class DispenseState extends State{

    public DispenseState() {

        System.out.println("Currently Vending machine is in DispenseState");

    }

    DispenseState(int itemId, VendingMachine vendingMachine)
    {
        System.out.println("Currently Vending machine is in DispenseState");
        dispenseItem(itemId,vendingMachine);
    }

    @Override
    public void dispenseItem(int itemId, VendingMachine vendingMachine) {
        Map<Integer,Integer> itemStockMap=vendingMachine.getItemStock();
        System.out.println("Produckt has been dispensed");
        int count=itemStockMap.get(itemId);
        count--;
        if(count==0)
                itemStockMap.remove(itemId);
        itemStockMap.put(itemId,count);
        vendingMachine.setState(new IdleState());
    }
}
