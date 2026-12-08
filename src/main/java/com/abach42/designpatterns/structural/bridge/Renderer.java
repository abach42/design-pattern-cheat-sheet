package com.abach42.designpatterns.structural.bridge;

import java.awt.geom.Point2D;

// "Implementor": R is what this renderer produces
public interface Renderer<R> {

    R renderCircle(double radius, Point2D center);

    R renderRectangle(double width, double height, Point2D topLeft);
}
