package com.abach42.designpatterns.creational.abstractfactory;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AbstractFactoryTest {

    // client code: only knows the abstract factory, gets a matching family
    private static String createFamily(AbstractFactory factory) {
        return factory.createProductA() + " " + factory.createProductB();
    }

    @Test
    @DisplayName("first factory creates the first family")
    void firstFactoryCreatesFirstFamily() {
        assertEquals("Name:ProductA1 Name:ProductB1", createFamily(new ConcreteFactory1()));
    }

    @Test
    @DisplayName("second factory creates the second family")
    void secondFactoryCreatesSecondFamily() {
        assertEquals("Name:ProductA2 Name:ProductB2", createFamily(new ConcreteFactory2()));
    }
}
