package com.abach42.designpatterns.behavioral.memento;

import com.abach42.designpatterns.behavioral.memento.Originator.Memento;
import java.util.ArrayDeque;
import java.util.Deque;

// keeps the snapshots without looking inside them
public class Caretaker {

    private final Deque<Memento> history = new ArrayDeque<>();

    public void save(Memento memento) {
        history.push(memento);
    }

    public Memento undo() {
        return history.pop();
    }
}
