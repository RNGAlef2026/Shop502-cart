package com.shop502.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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

    @Test
    void shouldNotBeEmptyAfterAddingOneProduct() {

        CartService cartService = new CartService();

        cartService.addProduct(12345, 5);

        assertFalse(cartService.isEmpty());
    }

    @Test
    void shouldHandleMultipleProducts() {

        CartService cartService = new CartService();

        cartService.addProduct(12345, 5);
        cartService.addProduct(456, 10);

        assertEquals(5, cartService.getQuantity(12345));
        assertEquals(10, cartService.getQuantity(456));
    }

    @Test
    void shouldKeepDifferentProductsInCart() {
        
        CartService cartService = new CartService();

        cartService.addProduct(12345, 5);
        cartService.addProduct(456, 10);

        assertEquals(5, cartService.getQuantity(12345));
        assertEquals(10, cartService.getQuantity(456));

        assertFalse(cartService.isEmpty());
    }

    @Test
    void shouldReturnZeroForUnknownProduct() {

    CartService cartService = new CartService();

    assertEquals(0, cartService.getQuantity(99999));

    }

    @Test
    void shouldBeEmptyWhenNoProductsExist() {

        CartService cartService = new CartService();

        assertTrue(cartService.isEmpty());
    } 

}