package com.abach42.designpatterns.behavioral.chain.simple;

import java.util.function.Consumer;

public class SecondHandler extends AbstractHandler {

    public SecondHandler(Consumer<String> output) {
        super(output);
    }

    @Override
    public void handle() {
        output.accept("second handler");
        handleNext();
    }
}
