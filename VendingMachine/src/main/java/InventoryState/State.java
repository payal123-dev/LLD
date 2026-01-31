package InventoryState;

import Entity.Coin;
import Entity.Item;
import org.VendingMachine.VendingMachine;

import java.util.List;

public abstract class State {

    public void fillItemInventory(VendingMachine vendingMachine, int itemId, int count) {

    }

    public void pressInsertCoinButton(VendingMachine vendingMachine) {

    }

    public void insertCoins(VendingMachine vendingMachine,Coin coin) {

    }

    public void pressSelectItemButton(VendingMachine vendingMachine) {

    }

     public void selectItem(VendingMachine vendingMachine,int itemId) {


    }

    public void refundAmount(Item item, VendingMachine vendingMachine) {
    }

    public void cancelItem(Item item, VendingMachine vendingMachine) {

    }

    public void dispenseItem(int itemId, VendingMachine vendingMachine) {

    }

    public void getChange(int userAmount,int itemPrice,VendingMachine vendingMachine) {

    }
}
