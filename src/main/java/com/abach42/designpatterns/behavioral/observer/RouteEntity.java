package com.abach42.designpatterns.behavioral.observer;

import java.awt.geom.Point2D;

// the state of the subject, shared by both observer variants
public record RouteEntity(String name, Point2D location, Point2D destination) {

    public double distance() {
        return location.distance(destination);
    }
}
