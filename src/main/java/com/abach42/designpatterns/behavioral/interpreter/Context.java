package com.abach42.designpatterns.behavioral.interpreter;

import java.util.Map;

public record Context(Map<String, Boolean> variables) {

    // an unknown variable is a mistake in the expression, not false
    public boolean lookup(String name) {
        Boolean value = variables.get(name);
        if (value == null) {
            throw new IllegalArgumentException("Unknown variable: " + name);
        }
        return value;
    }
}
