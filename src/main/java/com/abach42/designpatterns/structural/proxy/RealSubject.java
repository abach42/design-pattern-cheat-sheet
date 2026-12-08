package com.abach42.designpatterns.structural.proxy;

// stands for an object that is expensive to create, e.g. it loads a large file
public class RealSubject implements Subject {

    @Override
    public String getData() {
        return "real data";
    }
}
