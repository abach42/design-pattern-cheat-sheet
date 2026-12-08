package com.abach42.designpatterns.structural.decorator;

import java.math.BigDecimal;

public class FoamMilkDecorator extends Decorator {

    private static final BigDecimal PRICE = new BigDecimal("2.39");

    public FoamMilkDecorator(Component component) {
        super(component);
    }

    @Override
    public BigDecimal calculatePrice() {
        return component.calculatePrice().add(PRICE);
    }
}