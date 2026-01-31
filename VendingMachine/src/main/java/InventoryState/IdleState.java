package InventoryState;

import Entity.Coin;
import Entity.Item;
import org.VendingMachine.VendingMachine;

import java.util.Map;

public class IdleState extends State{

    public IdleState(){System.out.println("Currently Vending machine is in IdleState");
                 }

     @Override
     public void pressInsertCoinButton(VendingMachine vendingMachine) {
        System.out.println("insertCoin button pressed");
        vendingMachine.setState(new HasMoneyState());
    }


}
