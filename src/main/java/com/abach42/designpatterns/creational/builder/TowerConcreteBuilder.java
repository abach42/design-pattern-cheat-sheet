package com.abach42.designpatterns.creational.builder;

public class TowerConcreteBuilder extends Builder<TowerProduct> {

    @Override
    protected CoolerType coolerType() {
        return CoolerType.LARGE;
    }

    @Override
    protected TowerProduct create(String cpu, int ramGb, int diskGb, CoolerType cooler) {
        return new TowerProduct(cpu, ramGb, diskGb, cooler);
    }
}
