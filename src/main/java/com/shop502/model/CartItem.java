package com.shop502.model;

public class CartItem {
    
    private final int productID;
    private int quantity;

    public CartItem(int productID, int quantity) {
        this.productID = productID;
        this.quantity = quantity;
    }

    public int getProductId() {
        return productID;
    }

    public int getQuantity() {
        return quantity;
    }

    public void addQuantity(int amount) {
        quantity += amount;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    } 

}
