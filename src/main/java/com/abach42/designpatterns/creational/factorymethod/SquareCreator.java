package com.abach42.designpatterns.creational.factorymethod;

import java.awt.Point;

public class SquareCreator extends Creator {

    private static final int SIDE = 50;

    @Override
    protected Product createProduct(Point center) {
        return new SquareProduct(center, SIDE);
    }
}
