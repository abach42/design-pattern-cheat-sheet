package com.abach42.designpatterns.behavioral.observer.propertychange;

public class CalculateDurationObserver extends AbstractObserver {

    private static final int SPEED_KMH = 5;

    // does not read the distance another observer wrote: the order of observers must not matter
    public CalculateDurationObserver() {
        super(route -> route.setDuration((float) route.calculateDistance() / SPEED_KMH));
    }
}
