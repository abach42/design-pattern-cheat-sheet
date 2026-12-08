package com.abach42.designpatterns.creational.factorymethod;

import java.awt.Point;
import java.awt.Rectangle;
import java.awt.Shape;

public class SquareProduct implements Product {

    private final Point center;
    private final int side;

    public SquareProduct(Point center, int side) {
        this.center = center;
        this.side = side;
    }

    @Override
    public Shape getShape() {
        return new Rectangle(center.x - side / 2, center.y - side / 2, side, side);
    }
}
