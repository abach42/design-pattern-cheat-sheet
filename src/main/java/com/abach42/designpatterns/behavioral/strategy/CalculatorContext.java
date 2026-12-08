package com.abach42.designpatterns.behavioral.strategy;

import java.util.Objects;

public class CalculatorContext {

    private Strategy strategy;

    // a context never exists without a strategy
    public CalculatorContext(Strategy strategy) {
        setStrategy(strategy);
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = Objects.requireNonNull(strategy);
    }

    public int calculate(int firstOperand, int secondOperand) {
        return strategy.performOperation(firstOperand, secondOperand);
    }
}
