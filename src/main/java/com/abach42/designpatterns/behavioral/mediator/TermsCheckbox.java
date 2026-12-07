package com.abach42.designpatterns.behavioral.mediator;

public class TermsCheckbox extends Colleague {

    private boolean checked;

    public TermsCheckbox(Mediator mediator) {
        super(mediator);
    }

    public void setChecked(boolean checked) {
        this.checked = checked;
        changed();
    }

    public boolean isChecked() {
        return checked;
    }
}
