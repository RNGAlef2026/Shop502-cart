package com.shop502.ui;

import com.shop502.service.CartService;

import java.util.Map;
import java.util.Scanner;

public class ConsoleUI {

    private final Scanner scanner = new Scanner(System.in);
    private final CartService cartService = new CartService();

    public void start() {

        System.out.println("Por favor ingrese su nombre.");
        System.out.print("> ");

        String name = scanner.nextLine();

        System.out.println();
        System.out.println("Hola " + name + "! ¿Qué deseas modificar en tu carrito?");

        while (true) {

            System.out.print("> ");

            String command = scanner.nextLine();

            if (command.equalsIgnoreCase("bye")) {
                System.out.println("Adiós fue un gusto atenderte!");
                break;
            }

            String[] parts = command.split(" ");

            if (parts.length != 2) {
                System.out.println("Formato inválido. Usa: <idProducto> <cantidad>");
                continue;
            }

            try {

                int productId = Integer.parseInt(parts[0]);
                int quantity = Integer.parseInt(parts[1]);

                boolean existed = cartService.containsProduct(productId);

                cartService.addProduct(productId, quantity);

                System.out.println();

                if (quantity < 0 && !existed) {

                    System.out.println("Oops parece que no tienes el producto "
                            + productId
                            + " agregado a tu carrito.");

                } else {

                    printCart();

                }

                System.out.println();
                System.out.println("¿Qué más deseas hacer?");

            } catch (NumberFormatException e) {

                System.out.println("Formato inválido. Solo se permiten números.");

            }

        }

        scanner.close();

    }

    private void printCart() {

        if (cartService.isEmpty()) {
            System.out.println("Tu carrito está vacío.");
            return;
        }

        System.out.println("Tu carrito es:");

        for (Map.Entry<Integer, Integer> item : cartService.getProducts().entrySet()) {

            System.out.println("- "
                    + item.getKey()
                    + " con "
                    + item.getValue()
                    + " unidades");

        }

    }

}