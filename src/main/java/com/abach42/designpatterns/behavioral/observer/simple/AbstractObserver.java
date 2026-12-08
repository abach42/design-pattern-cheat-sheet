package com.abach42.designpatterns.behavioral.observer.simple;

public abstract class AbstractObserver {

    protected final Subject subject;

    protected AbstractObserver(Subject subject) {
        this.subject = subject;
    }

    public abstract void update();
}
