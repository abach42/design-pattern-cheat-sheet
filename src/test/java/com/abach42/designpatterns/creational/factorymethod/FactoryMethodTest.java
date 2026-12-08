package com.abach42.designpatterns.creational.factorymethod;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FactoryMethodTest {

    private final List<Point> centers = List.of(new Point(0, 0), new Point(100, 0));

    @Test
    @DisplayName("circle creator draws circles")
    void circleCreatorDrawsCircles() {
        Creator creator = new CircleCreator();
        List<Shape> shapes = creator.drawAt(centers);

        assertEquals(2, shapes.size());
        assertInstanceOf(Ellipse2D.class, shapes.getFirst());
        assertEquals(new Rectangle2D.Double(-20, -20, 40, 40), shapes.getFirst().getBounds2D());
    }

    @Test
    @DisplayName("square creator draws squares with the same operation")
    void squareCreatorDrawsSquares() {
        Creator creator = new SquareCreator();
        List<Shape> shapes = creator.drawAt(centers);

        assertEquals(2, shapes.size());
        assertInstanceOf(Rectangle.class, shapes.getFirst());
        assertEquals(new Rectangle2D.Double(-25, -25, 50, 50), shapes.getFirst().getBounds2D());
    }
}
