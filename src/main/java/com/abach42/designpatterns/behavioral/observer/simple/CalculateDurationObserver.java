package com.abach42.designpatterns.behavioral.observer.simple;

public class CalculateDurationObserver extends AbstractObserver {

    private static final double SPEED_KMH = 5;

    private double durationHours;

    public CalculateDurationObserver(Subject subject) {
        super(subject);
    }

    @Override
    public void update() {
        durationHours = subject.getRouteEntity().distance() / SPEED_KMH;
    }

    public double getDurationHours() {
        return durationHours;
    }
}
