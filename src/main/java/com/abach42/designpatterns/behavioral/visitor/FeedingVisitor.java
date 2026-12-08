package com.abach42.designpatterns.behavioral.visitor;

public class FeedingVisitor implements Visitor {

    private static final int MEAT_PER_LION_KG = 8;
    private static final int HAY_PER_ELEPHANT_KG = 100;

    private int meatKg;
    private int hayKg;

    @Override
    public void visit(LionElement lion) {
        meatKg += MEAT_PER_LION_KG;
    }

    @Override
    public void visit(ElephantElement elephant) {
        hayKg += HAY_PER_ELEPHANT_KG;
    }

    public int meatKg() {
        return meatKg;
    }

    public int hayKg() {
        return hayKg;
    }
}
