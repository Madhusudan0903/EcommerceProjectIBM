package com.example.service;
import com.example.model.Product;
import org.junit.Test;
import static org.junit.Assert.*;

public class PaymentServiceTest {

    @Test
    public void testSuccessfulPayment() {
        PaymentService payment = new PaymentService();
        boolean result = payment.makePayment(1000);

        assertTrue(result);
    }

    @Test
    public void testFailedPayment() {
        PaymentService payment = new PaymentService();
        boolean result = payment.makePayment(-10);

        assertFalse(result);
    }

    @Test
    public void testPaymentStatus() {
        PaymentService payment = new PaymentService();
        String status = payment.getPaymentStatus(true);

        assertEquals("Payment Successful", status);
    }
}
