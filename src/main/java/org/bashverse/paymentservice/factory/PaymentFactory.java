package org.bashverse.paymentservice.factory;

import org.bashverse.paymentservice.service.Payment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class PaymentFactory {

    @Autowired
    private ApplicationContext context;

    public Payment getPaymentMethod(String type) {
        switch (type.toLowerCase()) {
            case "creditcard":
                return context.getBean("creditCardPayment", Payment.class);
            case "upi":
                return context.getBean("upiPayment", Payment.class);
            default:
                throw new IllegalArgumentException("Unsupported payment type: " + type);
        }
    }
}
