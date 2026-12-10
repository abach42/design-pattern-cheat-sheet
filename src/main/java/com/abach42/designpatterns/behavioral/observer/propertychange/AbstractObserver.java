package com.abach42.designpatterns.behavioral.observer.propertychange;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

// the event pushes the new state, so observers need no reference to the subject
public abstract class AbstractObserver implements PropertyChangeListener {

    @Override
    public void propertyChange(PropertyChangeEvent event) {
        String propertyName = event.getPropertyName();
        if (!Subject.ROUTE_ENTITY.equals(propertyName)) {
            return;
        }
        RouteEntity route = (RouteEntity) event.getNewValue();
        onChange(route);
    }

    protected abstract void onChange(RouteEntity route);
}
