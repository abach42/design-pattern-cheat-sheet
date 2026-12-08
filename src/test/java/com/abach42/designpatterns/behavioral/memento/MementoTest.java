package com.abach42.designpatterns.behavioral.memento;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MementoTest {

    @Test
    @DisplayName("snapshots restore earlier states step by step")
    void snapshotsRestoreEarlierStates() {
        Originator originator = new Originator("foo");
        Caretaker caretaker = new Caretaker();

        caretaker.save(originator.createSnapshot());
        originator.append("bar");
        caretaker.save(originator.createSnapshot());
        originator.append("baz");
        assertEquals("foo, bar, baz", originator.getState());

        originator.restoreSnapshot(caretaker.undo());
        assertEquals("foo, bar", originator.getState());

        originator.restoreSnapshot(caretaker.undo());
        assertEquals("foo", originator.getState());
    }
}
