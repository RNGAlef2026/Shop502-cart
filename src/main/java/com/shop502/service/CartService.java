package com.shop502.service;

import java.util.HashMap;
import java.util.Map;

public class CartService {

    private final Map<Integer, Integer> cart = new HashMap<>();

    public void addProduct(int productId, int quantity) {

        int newQuantity = cart.getOrDefault(productId, 0) + quantity;

        if (newQuantity <= 0) {
            cart.remove(productId);
        } else {
            cart.put(productId, newQuantity);
        }
    }

    public int getQuantity(int productId) {
        return cart.getOrDefault(productId, 0);
    }

    public boolean isEmpty() {
        return cart.isEmpty();
    }

    public Map<Integer, Integer> getProducts() {
        return cart;
    }

    public boolean containsProduct(int productId) {
        return cart.containsKey(productId);
    }
}