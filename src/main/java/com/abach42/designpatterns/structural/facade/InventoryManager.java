package com.abach42.designpatterns.structural.facade;

import java.util.Map;

public class InventoryManager {

    private final Map<String, Integer> stock;

    public InventoryManager(Map<String, Integer> stock) {
        this.stock = Map.copyOf(stock);
    }

    public boolean checkStock(String product, int quantity) {
        return quantity > 0 && stock.getOrDefault(product, 0) >= quantity;
    }
}
