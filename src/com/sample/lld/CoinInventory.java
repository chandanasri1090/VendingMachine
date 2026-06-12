package com.sample.lld;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;


public class CoinInventory {
    private Map<Coin, Integer> coinsInMachine;

    CoinInventory() {
        this.coinsInMachine = new TreeMap<>(Comparator.comparingInt(Coin::getValue)
                                                      .reversed());
        this.coinsInMachine.put(Coin.ONE, 0);
        this.coinsInMachine.put(Coin.TWO, 0);
        this.coinsInMachine.put(Coin.FIVE, 0);
        this.coinsInMachine.put(Coin.TEN, 0);
        this.coinsInMachine.put(Coin.TWENTY, 0);

    }

    public int addCoins(Map<Coin, Integer> coinsByUser) {
        int amountAdded = 0;
        for (Map.Entry<Coin, Integer> coinEntry : coinsByUser.entrySet()) {
            amountAdded += (coinEntry.getKey()
                                     .getValue()
                            * coinEntry.getValue());
            Integer coinCnt = this.coinsInMachine.get(coinEntry.getKey());
            coinCnt += coinEntry.getValue();
            this.coinsInMachine.replace(coinEntry.getKey(), coinCnt);
        }
        return amountAdded;
    }

    public Map<Coin, Integer> getChange(int change) {
        Map<Coin, Integer> coinsToReturn = new HashMap<>();

        for (Map.Entry<Coin, Integer> coinEntry : coinsInMachine.entrySet()) {
            if (change == 0) {
                break;
            }
            Coin coin = coinEntry.getKey();
            int coinCnt = coinEntry.getValue()
                                   .intValue();
            int coinsToGet = change / coin.getValue();
            if (coinsToGet <= coinCnt) {
                coinEntry.setValue(coinCnt - coinsToGet);
                change -= (coinsToGet * coin.getValue());
                coinsToReturn.put(coin, coinsToGet);
            } else {
                coinEntry.setValue(0);
                change -= (coinCnt * coin.getValue());
                coinsToReturn.put(coin, coinCnt);
            }
        }
        return coinsToReturn;
    }

    public boolean canMakeChange(int change) {
        for (Map.Entry<Coin, Integer> coinEntry : coinsInMachine.entrySet()) {
            if (change == 0) {
                return true;
            }
            Coin coin = coinEntry.getKey();
            int coinCnt = coinEntry.getValue()
                                   .intValue();
            int coinsToGet = change / coin.getValue();
            if (coinsToGet <= coinCnt) {
                change -= (coinsToGet * coin.getValue());
            } else {
                change -= (coinCnt * coin.getValue());
            }
        }
        return false;
    }

    public long getBalance() {
        long balance = 0;
        for (Map.Entry<Coin, Integer> coinEntry : coinsInMachine.entrySet()) {
            Coin coin = coinEntry.getKey();
            Integer coinCnt = coinEntry.getValue();
            balance = balance + (coinCnt.intValue() * coin.getValue());
        }
        return balance;
    }
}
