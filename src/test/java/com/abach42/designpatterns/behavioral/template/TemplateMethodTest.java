package com.abach42.designpatterns.behavioral.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TemplateMethodTest {

    @Test
    @DisplayName("user processor overrides the hook and sorts by name")
    void userProcessorOverridesHook() {
        UserProcessor processor = new UserProcessor();
        processor.processData();

        assertEquals(List.of(new UserData("Alice"), new UserData("John")), processor.getSavedData());
    }

    @Test
    @DisplayName("product processor keeps the default hook")
    void productProcessorUsesDefaultHook() {
        ProductProcessor processor = new ProductProcessor();
        processor.processData();

        assertEquals(
                List.of(new ProductData("Laptop", 999), new ProductData("Phone", 599)),
                processor.getSavedData());
    }
}
