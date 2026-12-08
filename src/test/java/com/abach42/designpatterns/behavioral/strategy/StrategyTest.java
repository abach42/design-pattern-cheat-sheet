package com.abach42.designpatterns.behavioral.strategy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StrategyTest {

    @Test
    @DisplayName("the context calculates with the strategy it is given")
    void contextUsesItsStrategy() {
        CalculatorContext calculator = new CalculatorContext(new AdditionStrategy());
        assertEquals(8, calculator.calculate(2, 6));
    }

    @Test
    @DisplayName("the strategy can be swapped at runtime")
    void strategyCanBeSwapped() {
        CalculatorContext calculator = new CalculatorContext(new AdditionStrategy());

        calculator.setStrategy(new SubtractionStrategy());
        assertEquals(-4, calculator.calculate(2, 6));

        calculator.setStrategy(new MultiplicationStrategy());
        assertEquals(12, calculator.calculate(2, 6));

        calculator.setStrategy(new DivisionStrategy());
        assertEquals(3, calculator.calculate(6, 2));
    }

    @Test
    @DisplayName("division by zero throws an ArithmeticException")
    void divisionByZeroThrows() {
        CalculatorContext calculator = new CalculatorContext(new DivisionStrategy());

        assertThrows(ArithmeticException.class, () -> calculator.calculate(1, 0));
    }
}
