package com.shop502.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartServiceTest {

    @Test
    void shouldAddProductToCart() {

        CartService cartService = new CartService();

        cartService.addProduct(12345, 5);

        assertEquals(5, cartService.getQuantity(12345));

    }

    @Test
    void shouldAccumulateProductQuantity() {

        CartService cartService = new CartService();

        cartService.addProduct(12345, 5);
        cartService.addProduct(12345, 3);

        assertEquals(8, cartService.getQuantity(12345));
    }

    @Test
    void shouldRemoveProductWhenQuantityBecomesZero() {

        CartService cartService = new CartService();

        cartService.addProduct(12345, 5);
        cartService.addProduct(12345, -5);

        assertTrue(cartService.isEmpty());
    }

}