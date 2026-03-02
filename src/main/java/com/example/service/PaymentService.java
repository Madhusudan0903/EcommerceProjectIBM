package com.example.service;

public class PaymentService {

    public boolean makePayment(double amount) {
        if (amount <= 0) {
            return false;
        }
        return true; // assume payment success
    }

    public String getPaymentStatus(boolean status) {
        if (status) {
            return "Payment Successful";
        } else {
            return "Payment Failed";
        }
    }
}
