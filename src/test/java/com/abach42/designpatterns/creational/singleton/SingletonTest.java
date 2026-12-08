package com.abach42.designpatterns.creational.singleton;

import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class SingletonTest {

    @Test
    @DisplayName("holder singleton always returns the same instance")
    void holderSingletonReturnsSameInstance() {
        HolderSingleton first = HolderSingleton.getInstance();
        HolderSingleton second = HolderSingleton.getInstance();

        assertSame(first, second);
    }

    @Test
    @DisplayName("enum singleton is one instance by definition")
    void enumSingletonIsOneInstance() {
        EnumSingleton first = EnumSingleton.INSTANCE;
        EnumSingleton second = EnumSingleton.INSTANCE;

        assertSame(first, second);
    }
}
