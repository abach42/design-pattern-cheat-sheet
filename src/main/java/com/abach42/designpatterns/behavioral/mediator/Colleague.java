package com.abach42.designpatterns.behavioral.mediator;

public abstract class Colleague {

    private final Mediator mediator;

    protected Colleague(Mediator mediator) {
        this.mediator = mediator;
    }

    // a colleague only tells the mediator that it changed; it knows no other colleague
    protected void changed() {
        mediator.changed(this);
    }
}
