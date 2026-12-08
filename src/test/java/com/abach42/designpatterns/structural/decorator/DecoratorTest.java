package com.abach42.designpatterns.structural.decorator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class DecoratorTest {

    @DisplayName("decorators add their price to the component")
    @MethodSource("decoratorProvider")
    @ParameterizedTest(name = "{0}: price = {2}")
    void decoratorsAddUpThePrice(String name, Component component,
            BigDecimal expectedPrice) {
        BigDecimal actualPrice = component.calculatePrice();
        assertEquals(expectedPrice, actualPrice);
    }

    private static Stream<Arguments> decoratorProvider() {
        return Stream.of(
                Arguments.of(
                        "Espresso+Chocolate+FoamMilk",
                        new FoamMilkDecorator(
                                new ChocolateDecorator(
                                        new EspressoComponent()
                                )
                        ),
                        new BigDecimal("7.87")
                ),
                Arguments.of(
                        "DarkRoast+Soy",
                        new SoyDecorator(
                                new DarkRoastComponent()
                        ),
                        new BigDecimal("7.78")
                ),
                Arguments.of(
                        "FoamMilk+HouseBlend",
                        new FoamMilkDecorator(
                                new HouseBlendComponent()
                        ),
                        new BigDecimal("5.38")
                )
        );
    }
}