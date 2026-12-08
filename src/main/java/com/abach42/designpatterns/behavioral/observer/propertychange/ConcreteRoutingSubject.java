package com.abach42.designpatterns.behavioral.observer.propertychange;

import com.abach42.designpatterns.behavioral.observer.RouteEntity;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class ConcreteRoutingSubject implements Subject {

    private final PropertyChangeSupport propertyChangeSupport = new PropertyChangeSupport(this);
    private RouteEntity route;

    // PropertyChangeSupport notifies only if the new route differs from the old one
    @Override
    public void setRouteEntity(RouteEntity route) {
        RouteEntity oldRoute = this.route;
        this.route = route;
        propertyChangeSupport.firePropertyChange(ROUTE_ENTITY, oldRoute, route);
    }

    @Override
    public RouteEntity getRouteEntity() {
        return route;
    }

    @Override
    public void attachObserver(PropertyChangeListener listener) {
        propertyChangeSupport.addPropertyChangeListener(listener);
    }

    @Override
    public void detachObserver(PropertyChangeListener listener) {
        propertyChangeSupport.removePropertyChangeListener(listener);
    }
}
