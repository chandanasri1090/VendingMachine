package com.sample.lld.states;

import java.util.Map;

import com.sample.lld.Coin;
import com.sample.lld.VendingMachine;


public class DispenseState implements State {

    @Override
    public void insertCoin(VendingMachine machine, Map<Coin, Integer> coins) {
        System.out.println("Processing...");

    }

    @Override
    public void selectProduct(VendingMachine machine, String productName) {
        System.out.println("Product already selected");
    }

    @Override
    public void dispenseProduct(VendingMachine machine) {
        int price = machine.getSelectedSlot()
                           .getProduct()
                           .getPrice();
        int amountInserted = machine.getAmountInserted();
        int changeRequired = amountInserted - price;
        if (changeRequired > 0) {
            if (machine.getCoinInventory()
                       .canMakeChange(changeRequired)) {
                machine.getSelectedSlot()
                       .dispense();
                Map<Coin, Integer> changeToReturn = machine.getCoinInventory()
                                                           .getChange(changeRequired);
                System.out.println("Change returned : ");
                for (Map.Entry<Coin, Integer> coinEntry : changeToReturn.entrySet()) {
                    System.out.println(coinEntry.getKey() + " -> " + coinEntry.getValue());
                }
            } else {
                Map<Coin, Integer> changeToReturn = machine.getCoinInventory()
                                                           .getChange(amountInserted);
                System.out.println("Cannot return change.Transaction cancelled.Please try with exact price");
                for (Map.Entry<Coin, Integer> coinEntry : changeToReturn.entrySet()) {
                    System.out.println(coinEntry.getKey() + " -> " + coinEntry.getValue());
                }
            }
        } else {
            machine.getSelectedSlot()
                   .dispense();
        }
        machine.resetAmountInserted();
        machine.setSelectedSlot(null);
        machine.setState(new IdleState());

    }

    @Override
    public Map<Coin, Integer> refundFullMoney(VendingMachine machine) throws Exception {
        System.out.println("Product already selected");
        return null;
    }

}
