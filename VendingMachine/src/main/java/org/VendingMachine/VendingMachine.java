package org.VendingMachine;

import Entity.Coin;
import Entity.Item;
import InventoryState.IdleState;
import InventoryState.State;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class VendingMachine {

    Map<Integer, Item> itemMap=new HashMap<>();
    Map<Integer,Integer> itemStock=new HashMap<>();

    Map<Coin,Integer> machineCoinMap=new HashMap<>();
    int userAmount;
    State state;

    public VendingMachine() {
        this.state = new IdleState();
    }

    public Map<Integer, Item> getItemMap() {
        return itemMap;
    }

    public Map<Integer, Integer> getItemStock() {
        return itemStock;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }

    public Map<Coin, Integer> getMachineCoinMap() {
        return machineCoinMap;
    }

    public int getUserAmount() {
        return userAmount;
    }

    public void setUserAmount(int userAmount) {
        this.userAmount = userAmount;
    }

    public void fillItemInventory(Item item,int count) {
        Map<Integer,Item> itemMap= getItemMap();
        Map<Integer,Integer> itemStockMap= getItemStock();
        if(!itemMap.containsKey(item.getItemCode())) {
            itemMap.put(1,item);
        }
        itemStockMap.put(item.getItemCode(),itemStockMap.getOrDefault(item.getItemCode(),0)+count);
        itemMap.put(item.getItemCode(),item);
        System.out.println("inventory updated for item: "+item.getItemCode());
    }

    public void displayInventory()
    {
        Map<Integer,Integer> itemStockMap= getItemStock();
        for(Map.Entry<Integer,Integer> itemStock:itemStockMap.entrySet())
        {
            System.out.println("Item: "+itemStock.getKey()+" count:"+itemStock.getValue());
        }
    }
    public List<Coin> updateVendingCoinMap(int useramount) {
        List<Coin> coinList=new ArrayList<>();
        List<Integer> sortedCoins=machineCoinMap.keySet().stream().map(c->c.getValue()).sorted((o1, o2) -> o2-o1).collect(Collectors.toList());
        System.out.println("Vending machine map updated");
        while(useramount>0)
        {
            for(int amt:sortedCoins)
            {
                if(useramount>=amt)
                {
                    int coinCount=machineCoinMap.get(Coin.fromCode(amt));
                    coinCount-=(useramount/amt);
                    machineCoinMap.put(Coin.fromCode(amt),coinCount);
                    useramount-=(useramount/amt)*amt;
                    coinList.add(Coin.fromCode(amt));
                }

            }
        }
        return coinList;
    }

    public void fillMachineCoinMapWithChange()
    {
        machineCoinMap.put(Coin.PENNY,2);
        machineCoinMap.put(Coin.NICKEL,1);
    }


}
