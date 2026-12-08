package com.abach42.designpatterns.structural.bridge;

import com.abach42.designpatterns.structural.bridge.geom.Circle3D;
import com.abach42.designpatterns.structural.bridge.geom.Point3D;
import com.abach42.designpatterns.structural.bridge.geom.Rectangle3D;
import com.abach42.designpatterns.structural.bridge.geom.Shape3D;
import java.awt.geom.Point2D;

// "Concrete Implementor": places 2D shapes at z = 0
public class Renderer3D implements Renderer<Shape3D> {

    @Override
    public Circle3D renderCircle(double radius, Point2D center) {
        return new Circle3D(new Point3D(center.getX(), center.getY(), 0), radius);
    }

    @Override
    public Rectangle3D renderRectangle(double width, double height, Point2D topLeft) {
        return new Rectangle3D(new Point3D(topLeft.getX(), topLeft.getY(), 0), width, height);
    }
}
