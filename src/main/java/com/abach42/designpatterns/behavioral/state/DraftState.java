package com.abach42.designpatterns.behavioral.state;

public class DraftState implements State {

    @Override
    public void publish(Document context) {
        context.setState(new PublishedState());
    }

    @Override
    public void archive(Document context) {
        throw new IllegalStateException("Draft documents cannot be archived directly.");
    }

    @Override
    public String getName() {
        return "Draft";
    }
}
