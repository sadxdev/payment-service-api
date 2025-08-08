package org.bashverse.paymentservice.service.impl;

import org.bashverse.paymentservice.service.Payment;
import org.springframework.stereotype.Service;

@Service("upiPayment")
public class UPIPayment implements Payment {

    private String upiId;

    public void setUpiId(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing UPI payment of ₹" + amount +
                " via UPI ID: " + upiId);
    }
}
