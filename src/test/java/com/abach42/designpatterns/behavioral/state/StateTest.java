package com.abach42.designpatterns.behavioral.state;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class StateTest {

    @Test
    @DisplayName("a document goes from draft to published to archived")
    void validTransitions() {
        Document document = new Document();
        assertEquals("Draft", document.getStateName());

        document.publish();
        assertEquals("Published", document.getStateName());

        document.archive();
        assertEquals("Archived", document.getStateName());
    }

    @Test
    @DisplayName("each state rejects the transitions it does not allow")
    void invalidTransitions() {
        Document document = new Document();

        assertThrows(IllegalStateException.class, document::archive);
        document.publish();

        assertThrows(IllegalStateException.class, document::publish);
        document.archive();

        assertThrows(IllegalStateException.class, document::publish);
        assertThrows(IllegalStateException.class, document::archive);
    }
}
