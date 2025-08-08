package org.bashverse.paymentservice.controller;

import org.bashverse.paymentservice.factory.PaymentFactory;
import org.bashverse.paymentservice.service.impl.CreditCardPayment;
import org.bashverse.paymentservice.service.impl.UPIPayment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentFactory paymentFactory;

    @PostMapping("/process")
    public String processPayment(@RequestParam String type,
                                 @RequestParam double amount,
                                 @RequestParam(required = false) String cardNumber,
                                 @RequestParam(required = false) String upiId) {

        String message;
        switch (type.toLowerCase()) {
            case "creditcard":
                CreditCardPayment cc = (CreditCardPayment) paymentFactory.getPaymentMethod("creditcard");
                cc.setCardNumber(cardNumber);
                message = "Processing Credit Card payment of ₹" + amount; /*
                        " using card: " + cc.getMaskedCardNumber()*/
                break;

            case "upi":
                UPIPayment upi = (UPIPayment) paymentFactory.getPaymentMethod("upi");
                upi.setUpiId(upiId);
                message = "Processing UPI payment of ₹" + amount +
                        " via UPI ID: " + upiId;
                break;

            default:
                return "Unsupported payment method";
        }

        return message;
    }
}
