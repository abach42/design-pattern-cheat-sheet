package com.abach42.designpatterns.behavioral.state;

public class PublishedState implements State {

    @Override
    public void publish(Document context) {
        throw new IllegalStateException("Document already is published");
    }

    @Override
    public void archive(Document context) {
        context.setState(new ArchivedState());
    }

    @Override
    public String getName() {
        return "Published";
    }
}
