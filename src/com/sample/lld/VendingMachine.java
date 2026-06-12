package com.sample.lld;

import java.util.Map;

import com.sample.lld.states.IdleState;
import com.sample.lld.states.State;


public class VendingMachine {
    private Inventory inventory;
    private State currentState;
    private CoinInventory coinInventory;
    private int moneyInserted = 0;
    private Slot selectedSlot;

    public VendingMachine() {
        inventory = new Inventory();
        currentState = new IdleState();
        coinInventory = new CoinInventory();
    }

    public CoinInventory getCoinInventory() {
        return coinInventory;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public void setState(State newState) {
        currentState = newState;
    }

    public State getCurrentState() {
        return currentState;
    }

    public int getAmountInserted() {
        return moneyInserted;
    }

    public void addAmount(int amount) {
        this.moneyInserted += amount;
    }

    public void resetAmountInserted() {
        this.moneyInserted = 0;
    }

    public Slot getSelectedSlot() {
        return selectedSlot;
    }

    public void setSelectedSlot(Slot selectedSlot) {
        this.selectedSlot = selectedSlot;
    }

    public void insertCoin(Map<Coin, Integer> coinsByUser) {
        currentState.insertCoin(this, coinsByUser);
    }

    public void selectProduct(VendingMachine machine, String productName) {
        currentState.selectProduct(machine, productName);
    }

    public void dispenseProduct(VendingMachine machine) {
        currentState.dispenseProduct(machine);
    }

    public Map<Coin, Integer> refundFullMoney(VendingMachine machine) throws Exception {
        Map<Coin, Integer> moneyToRefund = currentState.refundFullMoney(machine);
        return moneyToRefund;

    }

}
