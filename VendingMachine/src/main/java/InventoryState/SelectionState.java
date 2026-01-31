package InventoryState;

import Entity.Coin;
import Entity.Item;
import org.VendingMachine.VendingMachine;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SelectionState extends State {
    public SelectionState() {

        System.out.println("Currently Vending machine is in SelectionState");

    }

    @Override
    public void selectItem(VendingMachine vendingMachine, int itemId) {

        Map<Integer, Item> itemMap=vendingMachine.getItemMap();
        Item item=itemMap.get(itemId);

        if(item.getPrice()>vendingMachine.getUserAmount())
        {
            System.out.println("Insufficent amount item price: "+item.getPrice()+ " user paid: "+vendingMachine.getUserAmount());
            refundAmount(item,vendingMachine);
        }
        else if(vendingMachine.getUserAmount()>item.getPrice())
        {
            getChange(vendingMachine.getUserAmount(),item.getPrice(),vendingMachine);
        }

        vendingMachine.setState(new DispenseState(itemId,vendingMachine));
    }

    @Override
    public void getChange(int userAmount,int itemPrice,VendingMachine vendingMachine) {

        List<Coin> coinList=vendingMachine.updateVendingCoinMap(userAmount-itemPrice);
        for(Coin coin:coinList)
        {
            System.out.println("Coin :"+coin.getValue()+" returned");
        }
    }

    @Override
    public void refundAmount(Item item, VendingMachine vendingMachine) {
        System.out.println("refunding full user amount: "+vendingMachine.getUserAmount());
        if(item.getPrice()>vendingMachine.getUserAmount())
        {
            List<Coin> coinList=vendingMachine.updateVendingCoinMap(vendingMachine.getUserAmount());
            for(Coin coin:coinList)
                System.out.println("Coin :"+coin.getValue()+" returned");
        }
        System.out.println();
        vendingMachine.setState(new IdleState());

    }

}
