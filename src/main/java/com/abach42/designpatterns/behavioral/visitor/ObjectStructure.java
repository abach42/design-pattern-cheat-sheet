package com.abach42.designpatterns.behavioral.visitor;

import java.util.ArrayList;
import java.util.List;

public class ObjectStructure {

    private final List<Element> animals = new ArrayList<>();

    public void addAnimal(Element animal) {
        animals.add(animal);
    }

    public void visitAnimals(Visitor visitor) {
        animals.forEach(animal -> animal.accept(visitor));
    }
}
