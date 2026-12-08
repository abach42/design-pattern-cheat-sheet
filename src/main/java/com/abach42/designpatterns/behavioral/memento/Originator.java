package com.abach42.designpatterns.behavioral.memento;

public class Originator {

    private String state;

    public Originator(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }

    public void append(String text) {
        state += ", " + text;
    }

    public Memento createSnapshot() {
        return new Memento(state);
    }

    public void restoreSnapshot(Memento memento) {
        state = memento.state;
    }

    // opaque to everyone else: only the originator can read the saved state
    public static final class Memento {

        private final String state;

        private Memento(String state) {
            this.state = state;
        }
    }
}
