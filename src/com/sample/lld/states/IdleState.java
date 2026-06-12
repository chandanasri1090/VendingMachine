package com.sample.lld.states;

import java.util.Map;

import com.sample.lld.Coin;
import com.sample.lld.VendingMachine;


public class IdleState implements State {

    @Override
    public void insertCoin(VendingMachine machine, Map<Coin, Integer> coins) {
        int amountAdded = machine.getCoinInventory()
                                 .addCoins(coins);
        machine.addAmount(amountAdded);
        machine.setState(new HasMoneyState());
    }

    @Override
    public void selectProduct(VendingMachine machine, String productCode) {
        System.out.println("Insert coin first to select product");

    }

    @Override
    public void dispenseProduct(VendingMachine machine) {
        System.out.println("No product selected");

    }

    @Override
    public Map<Coin, Integer> refundFullMoney(VendingMachine machine) throws Exception {
        System.out.println("No coin inserted");
        return null;
    }

}
