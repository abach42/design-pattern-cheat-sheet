package com.abach42.designpatterns.structural.bridge;

import java.awt.Shape;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;

// "Concrete Implementor"
public class Renderer2D implements Renderer<Shape> {

    @Override
    public Ellipse2D renderCircle(double radius, Point2D center) {
        return new Ellipse2D.Double(center.getX() - radius, center.getY() - radius, 2 * radius, 2 * radius);
    }

    @Override
    public Rectangle2D renderRectangle(double width, double height, Point2D topLeft) {
        return new Rectangle2D.Double(topLeft.getX(), topLeft.getY(), width, height);
    }
}
