package com.abach42.designpatterns.behavioral.observer.propertychange;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.Point;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ObserverPropertyChangeTest {

    private final RouteEntity route = new RouteEntity("way home", new Point(0, 0), new Point(20, 20));

    @Test
    @DisplayName("attached observers react to a new route")
    void attachedObserversReact() {
        Subject subject = new ConcreteRoutingSubject();
        subject.attachObserver(new CalculateDistanceObserver());
        subject.attachObserver(new CalculateDurationObserver());

        subject.setRouteEntity(route);

        assertEquals(28.284271, route.getDistance(), 0.000001);
        assertEquals(5.656854, route.getDuration(), 0.000001);
    }

    @Test
    @DisplayName("the order of the observers does not matter")
    void observerOrderDoesNotMatter() {
        Subject subject = new ConcreteRoutingSubject();
        subject.attachObserver(new CalculateDurationObserver());
        subject.attachObserver(new CalculateDistanceObserver());

        subject.setRouteEntity(route);

        assertEquals(28.284271, route.getDistance(), 0.000001);
        assertEquals(5.656854, route.getDuration(), 0.000001);
    }

    @Test
    @DisplayName("a detached observer no longer reacts")
    void detachedObserverDoesNotReact() {
        Subject subject = new ConcreteRoutingSubject();
        AbstractObserver durationObserver = new CalculateDurationObserver();
        subject.attachObserver(new CalculateDistanceObserver());
        subject.attachObserver(durationObserver);
        subject.detachObserver(durationObserver);

        subject.setRouteEntity(route);

        assertEquals(28.284271, route.getDistance(), 0.000001);
        assertEquals(0.0F, route.getDuration());
    }
}
