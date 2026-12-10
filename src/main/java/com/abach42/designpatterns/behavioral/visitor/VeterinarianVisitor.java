package com.abach42.designpatterns.behavioral.visitor;

import java.util.ArrayList;
import java.util.List;

public class VeterinarianVisitor implements Visitor {

    private static final int MAX_LION_WEIGHT_KG = 250;
    private static final int MAX_ELEPHANT_WEIGHT_KG = 6000;

    private final List<String> findings = new ArrayList<>();

    @Override
    public void visit(LionElement lion) {
        if (lion.weightKg() <= MAX_LION_WEIGHT_KG) {
            return;
        }
        String name = lion.name();
        findings.add(name + " is too heavy for a lion");
    }

    @Override
    public void visit(ElephantElement elephant) {
        if (elephant.weightKg() <= MAX_ELEPHANT_WEIGHT_KG) {
            return;
        }
        String name = elephant.name();
        findings.add(name + " is too heavy for an elephant");
    }

    public List<String> findings() {
        return List.copyOf(findings);
    }
}
