package com.abach42.designpatterns.creational.factorymethod;

import java.awt.Point;

public class CircleCreator extends Creator {

    private static final int RADIUS = 20;

    @Override
    protected Product createProduct(Point center) {
        return new CircleProduct(center, RADIUS);
    }
}
