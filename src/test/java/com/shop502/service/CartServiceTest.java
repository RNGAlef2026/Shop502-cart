package com.shop502.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class CartServiceTest {

    @Test
    void shouldAddNewProductToCart() {
        CartService cartService = new CartService();

        cartService.addProduct(12345, 5);

        assertEquals(5, cartService.getQuantity(12345));
    }
}