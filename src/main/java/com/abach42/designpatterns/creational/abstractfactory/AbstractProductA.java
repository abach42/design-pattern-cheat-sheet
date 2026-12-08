package com.abach42.designpatterns.creational.abstractfactory;

public abstract class AbstractProductA {

    private final String name;

    protected AbstractProductA(String name) {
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
