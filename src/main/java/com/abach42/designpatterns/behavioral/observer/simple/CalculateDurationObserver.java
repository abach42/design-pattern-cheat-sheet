package com.abach42.designpatterns.behavioral.observer.simple;

public class CalculateDurationObserver extends AbstractObserver {

    private static final int SPEED_KMH = 5;

    public CalculateDurationObserver(Subject subject) {
        super(subject);
    }

    @Override
    public void update() {
        RouteEntity route = subject.getRouteEntity();
        route.setDuration(calculateDuration(route));
    }

    // does not read the distance another observer wrote: the order of observers must not matter
    private float calculateDuration(RouteEntity route) {
        return (float) route.calculateDistance() / SPEED_KMH;
    }
}
