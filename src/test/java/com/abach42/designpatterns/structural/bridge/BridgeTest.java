package com.abach42.designpatterns.structural.bridge;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.abach42.designpatterns.structural.bridge.geom.Circle3D;
import com.abach42.designpatterns.structural.bridge.geom.Point3D;
import com.abach42.designpatterns.structural.bridge.geom.Rectangle3D;
import com.abach42.designpatterns.structural.bridge.geom.Shape3D;
import java.awt.Shape;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BridgeTest {

    private final Point2D center = new Point2D.Double(10, 10);

    @Test
    @DisplayName("the same circle drawn by a 2D renderer")
    void circleWith2DRenderer() {
        CircleShape<Shape> circle = new CircleShape<>(new Renderer2D(), 5.0, center);

        assertEquals(new Ellipse2D.Double(5, 5, 10, 10), circle.draw());
    }

    @Test
    @DisplayName("the same circle drawn by a 3D renderer")
    void circleWith3DRenderer() {
        CircleShape<Shape3D> circle = new CircleShape<>(new Renderer3D(), 5.0, center);

        assertEquals(new Circle3D(new Point3D(10, 10, 0), 5.0), circle.draw());
    }

    @Test
    @DisplayName("a rectangle drawn by a 3D renderer")
    void rectangleWith3DRenderer() {
        RectangleShape<Shape3D> rectangle = new RectangleShape<>(new Renderer3D(), 10.0, 5.0, new Point2D.Double(0, 0));

        assertEquals(new Rectangle3D(new Point3D(0, 0, 0), 10.0, 5.0), rectangle.draw());
    }
}
