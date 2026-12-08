package com.abach42.designpatterns.creational.prototype;

public class CirclePrototype extends Prototype {

    private final int radius;

    public CirclePrototype(int x, int y, String color, int radius) {
        super(x, y, color);
        this.radius = radius;
    }

    private CirclePrototype(CirclePrototype source) {
        super(source);
        this.radius = source.radius;
    }

    @Override
    public CirclePrototype copy() {
        return new CirclePrototype(this);
    }

    public int getRadius() {
        return radius;
    }

    @Override
    public boolean equals(Object other) {
        return super.equals(other) && radius == ((CirclePrototype) other).radius;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + radius;
    }
}
