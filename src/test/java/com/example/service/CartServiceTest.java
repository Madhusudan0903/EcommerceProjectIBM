package com.example.service;
import com.example.model.Product;
import org.junit.Test;
import static org.junit.Assert.*;

public class CartServiceTest {

    @Test
    public void testAddToCart() {
        CartService cart = new CartService();
        Product p = new Product(1, "Phone", 20000, 3);

        cart.addToCart(p);

        assertEquals(1, cart.getCartSize());
    }

    @Test
    public void testCalculateTotal() {
        CartService cart = new CartService();
        Product p1 = new Product(1, "Phone", 20000, 3);
        Product p2 = new Product(2, "Charger", 1000, 5);

        cart.addToCart(p1);
        cart.addToCart(p2);

        assertEquals(21000, cart.calculateTotal(), 0.01);
    }
}
