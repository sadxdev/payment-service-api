package org.bashverse.paymentservice.service.impl;

import org.bashverse.paymentservice.service.Payment;
import org.springframework.stereotype.Service;

@Service("creditCardPayment")
public class CreditCardPayment implements Payment {

    private String cardNumber; // Encapsulated sensitive data

    // In real scenarios, cardNumber might come from a secure vault or request payload
    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing Credit Card payment of ₹" + amount +
                " using card: " + getMaskedCardNumber());
    }

    private String getMaskedCardNumber() {
        return cardNumber != null && cardNumber.length() >= 4
                ? "****-****-****-" + cardNumber.substring(cardNumber.length() - 4)
                : "****-****-****-****";
    }
}
