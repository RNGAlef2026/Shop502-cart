package com.shop502.service;

import com.shop502.model.Cart;
import com.shop502.model.CartItem;

import java.util.HashMap;
import java.util.Map;

public class CartService {

    private final Cart cart = new Cart();

    public void addProduct(int productId, int quantity) {

        CartItem item = cart.getItem(productId);

        if (item == null) {

            if (quantity > 0) {
                cart.addItem(new CartItem(productId, quantity));
            }

            return;
        }

        item.addQuantity(quantity);

        if (item.getQuantity() <= 0) {
            cart.removeItem(productId);
        }
    }

    public int getQuantity(int productId) {

        CartItem item = cart.getItem(productId);

        if (item == null) {
            return 0;
        }

        return item.getQuantity();
    }

    public boolean isEmpty() {
        return cart.isEmpty();
    }

    public boolean containsProduct(int productId) {
        return cart.contains(productId);
    }

    public Map<Integer, Integer> getProducts() {

        Map<Integer, Integer> products = new HashMap<>();

        for (CartItem item : cart.getItems()) {
            products.put(item.getProductId(), item.getQuantity());
        }

        return products;
    }
}