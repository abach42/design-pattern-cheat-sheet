package com.abach42.designpatterns.creational.builder;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BuilderTest {

    private final Director director = new Director();

    @Test
    @DisplayName("barebone builder builds basic computer")
    void bareboneBuilderBuildsBasicComputer() {
        BareboneConcreteBuilder builder = new BareboneConcreteBuilder();
        director.constructBasicComputer(builder);

        assertEquals(new BareboneProduct("Intel Core i3", 16, 500, CoolerType.SMALL), builder.build());
    }

    @Test
    @DisplayName("barebone builder builds gaming computer")
    void bareboneBuilderBuildsGamingComputer() {
        BareboneConcreteBuilder builder = new BareboneConcreteBuilder();
        director.constructGamingComputer(builder);

        assertEquals(new BareboneProduct("Intel Core i9", 64, 2000, CoolerType.SMALL), builder.build());
    }

    @Test
    @DisplayName("tower builder builds basic computer")
    void towerBuilderBuildsBasicComputer() {
        TowerConcreteBuilder builder = new TowerConcreteBuilder();
        director.constructBasicComputer(builder);

        assertEquals(new TowerProduct("Intel Core i3", 16, 500, CoolerType.LARGE), builder.build());
    }

    @Test
    @DisplayName("tower builder builds gaming computer")
    void towerBuilderBuildsGamingComputer() {
        TowerConcreteBuilder builder = new TowerConcreteBuilder();
        director.constructGamingComputer(builder);

        assertEquals(new TowerProduct("Intel Core i9", 64, 2000, CoolerType.LARGE), builder.build());
    }
}
