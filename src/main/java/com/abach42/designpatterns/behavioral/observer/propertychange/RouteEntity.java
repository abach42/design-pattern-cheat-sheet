package com.abach42.designpatterns.behavioral.observer.propertychange;

import java.awt.Point;

public class RouteEntity {

    private final String name;
    private final Point location;
    private final Point destination;
    private double distance;
    private float duration;

    public RouteEntity(String name, Point location, Point destination) {
        this.name = name;
        this.location = location;
        this.destination = destination;
    }

    public String getName() {
        return name;
    }

    // derived from location and destination only, so observers do not depend on each other
    public double calculateDistance() {
        return location.distance(destination);
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public float getDuration() {
        return duration;
    }

    public void setDuration(float duration) {
        this.duration = duration;
    }
}
