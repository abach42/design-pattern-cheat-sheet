package com.abach42.designpatterns.structural.facade;

import java.math.BigDecimal;

public class PaymentProcessor {

    public boolean processPayment(BigDecimal amount) {
        return amount.signum() > 0;
    }
}
