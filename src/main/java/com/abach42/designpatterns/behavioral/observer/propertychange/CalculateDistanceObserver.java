package com.abach42.designpatterns.behavioral.observer.propertychange;

public class CalculateDistanceObserver extends AbstractObserver {

    private double distance;

    @Override
    protected void onChange(RouteEntity route) {
        distance = route.distance();
    }

    public double getDistance() {
        return distance;
    }
}
