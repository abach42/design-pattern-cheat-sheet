package com.abach42.designpatterns.behavioral.observer.propertychange;

public class CalculateDistanceObserver extends AbstractObserver {

    public CalculateDistanceObserver() {
        super(route -> route.setDistance(route.calculateDistance()));
    }
}
