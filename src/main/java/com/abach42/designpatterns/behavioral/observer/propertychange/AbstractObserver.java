package com.abach42.designpatterns.behavioral.observer.propertychange;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.function.Consumer;

public abstract class AbstractObserver implements PropertyChangeListener {

    private final Consumer<RouteEntity> onChange;

    protected AbstractObserver(Consumer<RouteEntity> onChange) {
        this.onChange = onChange;
    }

    @Override
    public void propertyChange(PropertyChangeEvent event) {
        if (Subject.ROUTE_ENTITY.equals(event.getPropertyName())) {
            onChange.accept((RouteEntity) event.getNewValue());
        }
    }
}
