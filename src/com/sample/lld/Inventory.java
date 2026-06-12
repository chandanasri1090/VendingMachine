package com.sample.lld;

import java.util.HashMap;
import java.util.Map;


public class Inventory {
    private Map<Integer, Slot> slots = new HashMap<>();

    public void addSlot(int id, Product product, int quantity) {
        this.slots.put(id, new Slot(id, product, quantity));
    }

    public Slot getSlot(int id) {
        return slots.get(id);
    }

    public void checkOut(Slot slot) {
        slot.dispense();
    }

    public Slot getProductSlot(String productName) {
        for (Map.Entry<Integer, Slot> entry : slots.entrySet()) {
            Slot slot = entry.getValue();
            if (slot.getProduct()
                    .getName()
                    .equals(productName) && !slot.isEmpty()) {
                return slot;
            }
        }
        return null;
    }
}
