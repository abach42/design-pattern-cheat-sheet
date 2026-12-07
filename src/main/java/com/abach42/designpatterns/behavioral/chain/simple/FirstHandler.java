package com.abach42.designpatterns.behavioral.chain.simple;

import java.util.function.Consumer;

public class FirstHandler extends AbstractHandler {

    public FirstHandler(Consumer<String> output) {
        super(output);
    }

    @Override
    public void handle() {
        output.accept("first handler");
        handleNext();
    }
}
