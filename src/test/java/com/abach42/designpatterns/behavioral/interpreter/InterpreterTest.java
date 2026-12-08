package com.abach42.designpatterns.behavioral.interpreter;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InterpreterTest {

    private final Context context = new Context(Map.of("a", true, "b", false, "c", true));

    @Test
    @DisplayName("a AND NOT (b OR c) is false")
    void expressionTree() {
        Expression expression = new AndExpression(
                new VariableExpression("a"),
                new NotExpression(
                        new OrExpression(
                                new VariableExpression("b"),
                                new VariableExpression("c")
                        )
                )
        );

        assertFalse(expression.interpret(context));
    }

    @Test
    @DisplayName("NOT b is true")
    void notExpression() {
        Expression expression = new NotExpression(new VariableExpression("b"));

        assertTrue(expression.interpret(context));
    }

    @Test
    @DisplayName("an unknown variable is reported")
    void unknownVariableThrows() {
        Expression expression = new VariableExpression("x");

        assertThrows(IllegalArgumentException.class, () -> expression.interpret(context));
    }
}
