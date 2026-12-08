package com.abach42.designpatterns.structural.flyweight;

public class UnsharedConcreteFlyweight implements Flyweight {

    private final String unsharedState;

    public UnsharedConcreteFlyweight(String unsharedState) {
        this.unsharedState = unsharedState;
    }

    @Override
    public String operation(String extrinsicState) {
        return "Unshared: " + unsharedState + ", Extrinsic: " + extrinsicState;
    }
}
