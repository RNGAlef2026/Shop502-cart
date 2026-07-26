package com.shop502.model;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Cart {

    private final Map<Integer, CartItem> items = new HashMap<>();

    public Collection<CartItem> getItems() {
        return items.values();
    }

    public CartItem getItem(int productId) {
        return items.get(productId);
    }

    public boolean contains(int productId) {
        return items.containsKey(productId);
    }

    public void addItem(CartItem item) {
        items.put(item.getProductId(), item);
    }

    public void removeItem(int productId) {
        items.remove(productId);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }
}