package com.example.service;
import com.example.model.Product;
import java.util.ArrayList;
import java.util.List;

public class CartService {

    private List<Product> cartItems = new ArrayList<>();

    public void addToCart(Product product) {
        if (product.getStock() > 0) {
            cartItems.add(product);
            product.reduceStock(1);
        }
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : cartItems) {
            total += p.getPrice();
        }
        return total;
    }

    public int getCartSize() {
        return cartItems.size();
    }
}
