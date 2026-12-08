package com.abach42.designpatterns.behavioral.observer.propertychange;

public class CalculateDurationObserver extends AbstractObserver {

    private static final double SPEED_KMH = 5;

    private double durationHours;

    @Override
    protected void onChange(RouteEntity route) {
        durationHours = route.distance() / SPEED_KMH;
    }

    public double getDurationHours() {
        return durationHours;
    }
}
