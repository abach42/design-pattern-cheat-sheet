package com.abach42.designpatterns.behavioral.observer.simple;

// pulls the new state from the subject and keeps its own result
public class CalculateDistanceObserver extends AbstractObserver {

    private double distance;

    public CalculateDistanceObserver(Subject subject) {
        super(subject);
    }

    @Override
    public void update() {
        distance = subject.getRouteEntity().distance();
    }

    public double getDistance() {
        return distance;
    }
}
