package com.abach42.designpatterns.behavioral.interpreter;

// "Nonterminal Expression"
public record OrExpression(Expression first, Expression second) implements Expression {

    @Override
    public boolean interpret(Context context) {
        return first.interpret(context) || second.interpret(context);
    }
}
