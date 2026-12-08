package com.abach42.designpatterns.behavioral.interpreter;

// "Nonterminal Expression"
public record NotExpression(Expression expression) implements Expression {

    @Override
    public boolean interpret(Context context) {
        return !expression.interpret(context);
    }
}
