package com.abach42.designpatterns.behavioral.mediator;

public class OrderButton extends Colleague {

    private boolean enabled;

    public OrderButton(Mediator mediator) {
        super(mediator);
    }

    public void click() {
        if (!enabled) {
            return;
        }
        changed();
    }

    public boolean isEnabled() {
        return enabled;
    }

    // package-private: only the mediator switches the button
    void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
