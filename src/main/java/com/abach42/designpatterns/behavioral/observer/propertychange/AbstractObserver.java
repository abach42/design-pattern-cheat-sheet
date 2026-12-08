package com.abach42.designpatterns.behavioral.observer.propertychange;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

// the event pushes the new state, so observers need no reference to the subject
public abstract class AbstractObserver implements PropertyChangeListener {

    @Override
    public void propertyChange(PropertyChangeEvent event) {
        if (Subject.ROUTE_ENTITY.equals(event.getPropertyName())) {
            onChange((RouteEntity) event.getNewValue());
        }
    }

    protected abstract void onChange(RouteEntity route);
}
