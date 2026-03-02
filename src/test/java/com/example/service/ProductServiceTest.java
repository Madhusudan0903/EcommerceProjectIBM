package com.example.service;
import com.example.model.Product;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProductServiceTest {

    @Test
    public void testAddProduct() {
        ProductService service = new ProductService();
        Product p = new Product(1, "Laptop", 50000, 5);

        service.addProduct(p);

        assertEquals(1, service.getTotalProducts());
    }

    @Test
    public void testGetProductById() {
        ProductService service = new ProductService();
        Product p = new Product(1, "Laptop", 50000, 5);

        service.addProduct(p);

        assertEquals("Laptop", service.getProductById(1).getName());
    }
}
