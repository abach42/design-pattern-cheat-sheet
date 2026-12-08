package com.abach42.designpatterns.structural.facade;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FacadeTest {

    private final OrderFacade facade = new OrderFacade();

    @Test
    @DisplayName("one call places the order across all subsystems")
    void placesOrder() {
        assertEquals("Shipping 2 units of Laptop", facade.placeOrder("Laptop", 2, new BigDecimal("2000.00")));
    }

    @Test
    @DisplayName("the facade stops when the stock is too low")
    void stopsWhenStockTooLow() {
        assertEquals("Order failed: not enough stock", facade.placeOrder("Laptop", 10, new BigDecimal("2000.00")));
    }

    @Test
    @DisplayName("the facade stops when the payment is declined")
    void stopsWhenPaymentDeclined() {
        assertEquals("Order failed: payment declined", facade.placeOrder("Laptop", 2, BigDecimal.ZERO));
    }
}
