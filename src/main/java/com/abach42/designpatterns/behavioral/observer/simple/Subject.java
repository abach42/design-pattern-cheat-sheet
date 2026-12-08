package com.abach42.designpatterns.behavioral.observer.simple;

import com.abach42.designpatterns.behavioral.observer.RouteEntity;

public interface Subject {

    void attachObserver(AbstractObserver observer);

    void detachObserver(AbstractObserver observer);

    void notifyObservers();

    void setRouteEntity(RouteEntity route);

    RouteEntity getRouteEntity();
}
