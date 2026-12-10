package com.abach42.designpatterns.behavioral.mediator;

// concrete mediator: the only place that knows how the colleagues work together
public class OrderDialog implements Mediator {

    private final TermsCheckbox termsCheckbox = new TermsCheckbox(this);
    private final OrderButton orderButton = new OrderButton(this);
    private final StatusLabel statusLabel = new StatusLabel(this);

    public OrderDialog() {
        changed(termsCheckbox);
    }

    @Override
    public void changed(Colleague sender) {
        if (sender == termsCheckbox) {
            boolean accepted = termsCheckbox.isChecked();
            orderButton.setEnabled(accepted);
            statusLabel.setText(accepted ? "ready to order" : "accept the terms first");
            return;
        }
        if (sender != orderButton) {
            return;
        }
        orderButton.setEnabled(false);
        statusLabel.setText("order placed");
    }

    public TermsCheckbox termsCheckbox() {
        return termsCheckbox;
    }

    public OrderButton orderButton() {
        return orderButton;
    }

    public StatusLabel statusLabel() {
        return statusLabel;
    }
}
