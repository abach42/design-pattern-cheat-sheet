package com.abach42.designpatterns.structural.facade;

import java.math.BigDecimal;
import java.util.Map;

// one simple entry point; the client does not know the order of the subsystem calls
public class OrderFacade {

    private static final Map<String, Integer> DEFAULT_STOCK = Map.of("Laptop", 5);

    private final PaymentProcessor paymentProcessor;
    private final InventoryManager inventoryManager;
    private final ShippingService shippingService;

    public OrderFacade(PaymentProcessor paymentProcessor, InventoryManager inventoryManager,
            ShippingService shippingService) {
        this.paymentProcessor = paymentProcessor;
        this.inventoryManager = inventoryManager;
        this.shippingService = shippingService;
    }

    public OrderFacade() {
        this(new PaymentProcessor(), new InventoryManager(DEFAULT_STOCK), new ShippingService());
    }

    public String placeOrder(String product, int quantity, BigDecimal amount) {
        if (!inventoryManager.checkStock(product, quantity)) {
            return "Order failed: not enough stock";
        }
        if (!paymentProcessor.processPayment(amount)) {
            return "Order failed: payment declined";
        }
        return shippingService.shipProduct(product, quantity);
    }
}
