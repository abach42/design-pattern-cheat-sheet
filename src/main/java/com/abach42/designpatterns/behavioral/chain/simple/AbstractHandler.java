package com.abach42.designpatterns.behavioral.chain.simple;

import java.util.function.Consumer;

public abstract class AbstractHandler {

    protected final Consumer<String> output;
    private AbstractHandler next;

    protected AbstractHandler(Consumer<String> output) {
        this.output = output;
    }

    public void setNext(AbstractHandler next) {
        this.next = next;
    }

    public abstract void handle();

    protected void handleNext() {
        if (next == null) {
            return;
        }
        next.handle();
    }
}
