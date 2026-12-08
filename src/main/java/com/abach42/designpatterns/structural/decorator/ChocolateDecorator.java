package com.abach42.designpatterns.structural.decorator;

import java.math.BigDecimal;

public class ChocolateDecorator extends Decorator {

    private static final BigDecimal PRICE = new BigDecimal("1.99");

    public ChocolateDecorator(Component component) {
        super(component);
    }

    @Override
    public BigDecimal calculatePrice() {
        return component.calculatePrice().add(PRICE);
    }
}