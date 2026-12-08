package com.abach42.designpatterns.structural.bridge;

// "Abstraction": holding a renderer is the bridge
public abstract class AbstractShape<R> {

    protected final Renderer<R> renderer;

    protected AbstractShape(Renderer<R> renderer) {
        this.renderer = renderer;
    }

    public abstract R draw();
}
