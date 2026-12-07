package com.abach42.designpatterns.behavioral.mediator;

public class StatusLabel extends Colleague {

    private String text = "";

    public StatusLabel(Mediator mediator) {
        super(mediator);
    }

    public String getText() {
        return text;
    }

    // package-private: only the mediator writes the label
    void setText(String text) {
        this.text = text;
    }
}
