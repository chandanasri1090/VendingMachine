package com.sample.lld.states;

import java.util.Map;

import com.sample.lld.Coin;
import com.sample.lld.VendingMachine;


public interface State {

    public void insertCoin(VendingMachine machine, Map<Coin, Integer> coins);

    public void selectProduct(VendingMachine machine, String productName);

    public void dispenseProduct(VendingMachine machine);

    public Map<Coin, Integer> refundFullMoney(VendingMachine machine) throws Exception;

}
