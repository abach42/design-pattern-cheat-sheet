package com.abach42.designpatterns.behavioral.visitor;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class VisitorTest {

    private ObjectStructure zoo;

    @BeforeEach
    void setUp() {
        zoo = new ObjectStructure();
        zoo.addAnimal(new LionElement("Leo", 190));
        zoo.addAnimal(new LionElement("Kira", 260));
        zoo.addAnimal(new ElephantElement("Tembo", 5000));
    }

    @Test
    @DisplayName("feeding visitor adds up the food per species")
    void feedingVisitorAddsUpFood() {
        FeedingVisitor feeding = new FeedingVisitor();
        zoo.visitAnimals(feeding);

        assertEquals(16, feeding.meatKg());
        assertEquals(100, feeding.hayKg());
    }

    @Test
    @DisplayName("veterinarian visitor checks the weight per species")
    void veterinarianVisitorChecksWeight() {
        VeterinarianVisitor veterinarian = new VeterinarianVisitor();
        zoo.visitAnimals(veterinarian);

        assertEquals(List.of("Kira is too heavy for a lion"), veterinarian.findings());
    }
}
