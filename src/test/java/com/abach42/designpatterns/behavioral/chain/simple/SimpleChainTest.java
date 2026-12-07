package com.abach42.designpatterns.behavioral.chain.simple;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SimpleChainTest {

    @Test
    @DisplayName("every handler runs and passes on")
    void everyHandlerRunsAndPassesOn() {
        List<String> output = new ArrayList<>();

        AbstractHandler firstHandler = new FirstHandler(output::add);
        AbstractHandler secondHandler = new SecondHandler(output::add);
        firstHandler.setNext(secondHandler);
        firstHandler.handle();

        assertEquals(List.of("first handler", "second handler"), output);
    }
}
