package com.abach42.designpatterns.structural.bridge;

import java.awt.Shape;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

// "Concrete Implementor"
public class Renderer2D implements Renderer<Shape> {

    @Override
    public Ellipse2D renderCircle(double radius, Point2D center) {
        double x = center.getX();
        double y = center.getY();
        return new Ellipse2D.Double(x - radius, y - radius, 2 * radius, 2 * radius);
    }

    @Override
    public Rectangle2D renderRectangle(double width, double height, Point2D topLeft) {
        double x = topLeft.getX();
        double y = topLeft.getY();
        return new Rectangle2D.Double(x, y, width, height);
    }
}
