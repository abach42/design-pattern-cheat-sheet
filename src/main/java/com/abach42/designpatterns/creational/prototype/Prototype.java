package com.abach42.designpatterns.creational.prototype;

import java.util.Objects;

public abstract class Prototype {

    private int x;
    private int y;
    private final String color;

    protected Prototype(int x, int y, String color) {
        this.x = x;
        this.y = y;
        this.color = color;
    }

    protected Prototype(Prototype source) {
        this(source.x, source.y, source.color);
    }

    // named copy() instead of clone() to stay away from Object.clone() and Cloneable
    public abstract Prototype copy();

    public void moveTo(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String getColor() {
        return color;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }

        Prototype prototype = (Prototype) other;
        return x == prototype.x && y == prototype.y && Objects.equals(color, prototype.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y, color);
    }
}
