package com.sample.lld.states;

import java.util.Map;
import java.util.Objects;

import com.sample.lld.Coin;
import com.sample.lld.Slot;
import com.sample.lld.VendingMachine;


public class HasMoneyState implements State {

    @Override
    public void insertCoin(VendingMachine machine, Map<Coin, Integer> coins) {
        int amountAdded = machine.getCoinInventory()
                                 .addCoins(coins);
        machine.addAmount(amountAdded);

    }

    @Override
    public void selectProduct(VendingMachine machine, String productName) {
        Slot slot = machine.getInventory()
                           .getProductSlot(productName);
        if (Objects.isNull(slot)) {
            throw new RuntimeException(productName + " is currently unavailable ");
        }
        if (slot.getProduct()
                .getPrice() > machine.getAmountInserted()) {
            throw new RuntimeException("In sufficient balance");
        } else {
            machine.setSelectedSlot(slot);
            machine.setState(new DispenseState());
        }

    }

    @Override
    public void dispenseProduct(VendingMachine machine) {
        System.out.println("Select product first");

    }

    @Override
    public Map<Coin, Integer> refundFullMoney(VendingMachine machine) throws Exception {
        System.out.println("Returned the full amount back in the Coin Dispense Tray");
        machine.setState(new IdleState());
        Map<Coin, Integer> moneyToRefund = machine.getCoinInventory()
                                                  .getChange(machine.getAmountInserted());
        machine.resetAmountInserted();
        return moneyToRefund;

    }

}
