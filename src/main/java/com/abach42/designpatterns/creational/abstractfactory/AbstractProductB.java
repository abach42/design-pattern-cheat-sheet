package com.abach42.designpatterns.creational.abstractfactory;

public abstract class AbstractProductB {

    private final String name;

    protected AbstractProductB(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Name:" + name;
    }
}
