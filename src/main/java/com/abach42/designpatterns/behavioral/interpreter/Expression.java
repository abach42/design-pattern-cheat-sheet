package com.abach42.designpatterns.behavioral.interpreter;

// sealed: the grammar is closed, every rule is listed here
public sealed interface Expression
        permits VariableExpression, AndExpression, OrExpression, NotExpression {

    boolean interpret(Context context);
}
