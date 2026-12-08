package com.abach42.designpatterns.creational.abstractfactory;

public abstract class AbstractProductB {

    private final String id;

    protected AbstractProductB(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Id:" + id;
    }
}
