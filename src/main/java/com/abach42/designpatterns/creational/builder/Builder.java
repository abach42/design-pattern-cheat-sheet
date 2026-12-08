package com.abach42.designpatterns.creational.builder;

import java.util.Objects;

public abstract class Builder<P> {

    private String cpu;
    private int ramGb;
    private int diskGb;
    private CoolerType cooler;

    public Builder<P> withCpu(String cpu) {
        this.cpu = cpu;
        return this;
    }

    public Builder<P> withRamGb(int ramGb) {
        this.ramGb = ramGb;
        return this;
    }

    public Builder<P> withDiskGb(int diskGb) {
        this.diskGb = diskGb;
        return this;
    }

    // each concrete builder knows which cooler fits its case
    public Builder<P> addCooler() {
        this.cooler = coolerType();
        return this;
    }

    public P build() {
        Objects.requireNonNull(cpu, "set a cpu before build()");
        Objects.requireNonNull(cooler, "call addCooler() before build()");
        return create(cpu, ramGb, diskGb, cooler);
    }

    protected abstract CoolerType coolerType();

    protected abstract P create(String cpu, int ramGb, int diskGb, CoolerType cooler);
}
