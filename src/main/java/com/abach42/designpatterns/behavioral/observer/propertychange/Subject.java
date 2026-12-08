package com.abach42.designpatterns.behavioral.observer.propertychange;

import com.abach42.designpatterns.behavioral.observer.RouteEntity;
import java.beans.PropertyChangeListener;

public interface Subject {

    String ROUTE_ENTITY = "routeEntity";

    void setRouteEntity(RouteEntity route);

    RouteEntity getRouteEntity();

    void attachObserver(PropertyChangeListener listener);

    void detachObserver(PropertyChangeListener listener);
}
