package com.shop502.service;

import java.util.HashMap;
import java.util.Map;

public class CartService {

    private final Map<Integer, Integer> cart = new HashMap<>();

    public void addProduct(int productId, int quantity) {
        cart.put(productId, cart.getOrDefault(productId, 0) + quantity);
    }

    public int getQuantity(int productId) {
        return cart.getOrDefault(productId, 0);
    }
}