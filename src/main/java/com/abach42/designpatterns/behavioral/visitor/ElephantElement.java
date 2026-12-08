package com.abach42.designpatterns.behavioral.visitor;

public record ElephantElement(String name, int weightKg) implements Element {

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
