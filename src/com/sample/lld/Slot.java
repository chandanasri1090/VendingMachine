package com.sample.lld;

public class Slot {
    private int id;
    private Product product;
    private int quantity;

    public Slot(int id, Product product, int quantity) {
        this.id = id;
        this.product = product;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isEmpty() {
        return quantity <= 0;
    }

    public void dispense() {
        if (quantity > 0) {
            quantity--;
        }
    }

    public void replenish(int quantity) {
        this.quantity += quantity;
    }

    public void reStock(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }
}
