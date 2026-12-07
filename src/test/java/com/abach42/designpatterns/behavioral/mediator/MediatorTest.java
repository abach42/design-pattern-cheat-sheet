package com.abach42.designpatterns.behavioral.mediator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MediatorTest {

    @Test
    @DisplayName("the dialog coordinates checkbox, button and label")
    void dialogCoordinatesColleagues() {
        OrderDialog dialog = new OrderDialog();
        assertFalse(dialog.orderButton().isEnabled());
        assertEquals("accept the terms first", dialog.statusLabel().getText());

        dialog.termsCheckbox().setChecked(true);
        assertTrue(dialog.orderButton().isEnabled());
        assertEquals("ready to order", dialog.statusLabel().getText());

        dialog.orderButton().click();
        assertFalse(dialog.orderButton().isEnabled());
        assertEquals("order placed", dialog.statusLabel().getText());
    }
}
