package com.abach42.designpatterns.behavioral.observer.simple;

import com.abach42.designpatterns.behavioral.observer.RouteEntity;
import java.util.ArrayList;
import java.util.List;

public class ConcreteRoutingSubject implements Subject {

    private final List<AbstractObserver> observers = new ArrayList<>();
    private RouteEntity route;

    @Override
    public void attachObserver(AbstractObserver observer) {
        observers.add(observer);
    }

    @Override
    public void detachObserver(AbstractObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        observers.forEach(AbstractObserver::update);
    }

    @Override
    public void setRouteEntity(RouteEntity route) {
        this.route = route;
        notifyObservers();
    }

    @Override
    public RouteEntity getRouteEntity() {
        return route;
    }
}
