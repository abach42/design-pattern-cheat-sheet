package com.abach42.designpatterns.behavioral.visitor;

// elements only hold data; the operations live in the visitors
public record LionElement(String name, int weightKg) implements Element {

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
