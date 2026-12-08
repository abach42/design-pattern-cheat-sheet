package com.abach42.designpatterns.creational.builder;

// knows the recipes, not the concrete product
public class Director {

    public void constructBasicComputer(Builder<?> builder) {
        builder.withCpu("Intel Core i3")
                .withRamGb(16)
                .withDiskGb(500)
                .addCooler();
    }

    public void constructGamingComputer(Builder<?> builder) {
        builder.withCpu("Intel Core i9")
                .withRamGb(64)
                .withDiskGb(2000)
                .addCooler();
    }
}
