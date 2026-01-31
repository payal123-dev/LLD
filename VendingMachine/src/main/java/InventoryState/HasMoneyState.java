package InventoryState;

import Entity.Coin;
import Entity.Item;
import org.VendingMachine.VendingMachine;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HasMoneyState extends State{

    public HasMoneyState(){System.out.println("Currently Vending machine is in HasMoneyState");
    }

    @Override
    public void insertCoins(VendingMachine vendingMachine, Coin coin) {
            Map<Coin,Integer> coinCountMap=vendingMachine.getMachineCoinMap();
            coinCountMap.put(coin,coinCountMap.getOrDefault(coin,0)+1);
            vendingMachine.setUserAmount(vendingMachine.getUserAmount()+coin.getValue());
    }
    @Override
    public void pressSelectItemButton(VendingMachine vendingMachine) {
        vendingMachine.setState(new SelectionState());
    }

    @Override
    public void refundAmount(Item item, VendingMachine vendingMachine) {
        System.out.println("refunding full user amount: "+vendingMachine.getUserAmount());
        if(item.getPrice()>vendingMachine.getUserAmount())
        {
            List<Coin> coinList=vendingMachine.updateVendingCoinMap(vendingMachine.getUserAmount());
            for(Coin coin:coinList)
                System.out.print(" "+coin.getValue());
        }
        System.out.println();
        vendingMachine.setState(new IdleState());

    }




}
