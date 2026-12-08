package com.abach42.designpatterns.structural.proxy;

import java.util.function.Supplier;

// virtual proxy: creates the expensive real subject only when it is needed
public class Proxy implements Subject {

    private final Supplier<Subject> realSubjectFactory;
    private Subject realSubject;

    public Proxy(Supplier<Subject> realSubjectFactory) {
        this.realSubjectFactory = realSubjectFactory;
    }

    @Override
    public String getData() {
        if (realSubject == null) {
            realSubject = realSubjectFactory.get();
        }

        return realSubject.getData();
    }
}
