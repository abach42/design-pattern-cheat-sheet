package com.abach42.designpatterns.creational.builder;

public class BareboneConcreteBuilder extends Builder<BareboneProduct> {

    @Override
    protected CoolerType coolerType() {
        return CoolerType.SMALL;
    }

    @Override
    protected BareboneProduct create(String cpu, int ramGb, int diskGb, CoolerType cooler) {
        return new BareboneProduct(cpu, ramGb, diskGb, cooler);
    }
}
