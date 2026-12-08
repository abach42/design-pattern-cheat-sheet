package com.abach42.designpatterns.creational.prototype;

public class SquarePrototype extends Prototype {

    private final int side;

    public SquarePrototype(int x, int y, String color, int side) {
        super(x, y, color);
        this.side = side;
    }

    private SquarePrototype(SquarePrototype source) {
        super(source);
        this.side = source.side;
    }

    @Override
    public SquarePrototype copy() {
        return new SquarePrototype(this);
    }

    public int getSide() {
        return side;
    }

    @Override
    public boolean equals(Object other) {
        return super.equals(other) && side == ((SquarePrototype) other).side;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + side;
    }
}
