package com.abach42.designpatterns.structural.decorator;

import java.math.BigDecimal;

public class SoyDecorator extends Decorator {

    private static final BigDecimal PRICE = new BigDecimal("3.29");

    public SoyDecorator(Component component) {
        super(component);
    }

    @Override
    public BigDecimal calculatePrice() {
        return component.calculatePrice().add(PRICE);
    }
}