package org.VendingMachine;

import Entity.Coin;
import Entity.Item;

public class Main {
    public static void main(String[] args) {

    VendingMachine vendingMachine=new VendingMachine();

        Item item=new Item("Coke",10,1);
        vendingMachine.fillItemInventory(item,2);
        vendingMachine.fillMachineCoinMapWithChange();
        vendingMachine.getState().pressInsertCoinButton(vendingMachine);
        vendingMachine.getState().insertCoins(vendingMachine, Coin.QUARTER);
        vendingMachine.getState().pressSelectItemButton(vendingMachine);
        vendingMachine.getState().selectItem(vendingMachine,1);
        vendingMachine.displayInventory();

    }
}