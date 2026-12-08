package com.abach42.designpatterns.creational.factorymethod;

import java.awt.Point;
import java.awt.Shape;
import java.util.List;

public abstract class Creator {

    // the operation relies on the factory method and never knows the concrete product
    public List<Shape> drawAt(List<Point> centers) {
        return centers.stream()
                .map(this::createProduct)
                .map(Product::getShape)
                .toList();
    }

    // the factory method: subclasses decide which product is created
    protected abstract Product createProduct(Point center);
}
