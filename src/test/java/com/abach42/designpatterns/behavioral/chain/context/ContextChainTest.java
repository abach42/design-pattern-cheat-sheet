package com.abach42.designpatterns.behavioral.chain.context;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ContextChainTest {

    @Test
    @DisplayName("the first handler that can handle the request answers it")
    void firstMatchingHandlerAnswers() {
        AbstractHandler chain = AbstractHandler.initializeChain(
                new JuniorHandler(),
                new AdultHandler(),
                new SeniorHandler()
        );

        assertEquals("junior", chain.handle(new Member("Tom", 12)));
        assertEquals("adult", chain.handle(new Member("John", 50)));
        assertEquals("senior", chain.handle(new Member("Doe", 70)));
    }

    @Test
    @DisplayName("a request can reach the end of the chain unhandled")
    void requestCanStayUnhandled() {
        AbstractHandler chain = AbstractHandler.initializeChain(
                new JuniorHandler(),
                new AdultHandler()
        );

        assertThrows(IllegalStateException.class, () -> chain.handle(new Member("Doe", 70)));
    }
}
