package com.abach42.designpatterns.behavioral.observer.simple;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.abach42.designpatterns.behavioral.observer.RouteEntity;
import java.awt.geom.Point2D;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ObserverSimpleTest {

    private final RouteEntity route =
            new RouteEntity("way home", new Point2D.Double(0, 0), new Point2D.Double(20, 20));

    @Test
    @DisplayName("attached observers react to a new route")
    void attachedObserversReact() {
        Subject subject = new ConcreteRoutingSubject();
        CalculateDistanceObserver distanceObserver = new CalculateDistanceObserver(subject);
        CalculateDurationObserver durationObserver = new CalculateDurationObserver(subject);
        subject.attachObserver(distanceObserver);
        subject.attachObserver(durationObserver);

        subject.setRouteEntity(route);

        assertEquals(28.284271, distanceObserver.getDistance(), 0.000001);
        assertEquals(5.656854, durationObserver.getDurationHours(), 0.000001);
    }

    @Test
    @DisplayName("a detached observer no longer reacts")
    void detachedObserverDoesNotReact() {
        Subject subject = new ConcreteRoutingSubject();
        CalculateDurationObserver durationObserver = new CalculateDurationObserver(subject);
        subject.attachObserver(durationObserver);
        subject.detachObserver(durationObserver);

        subject.setRouteEntity(route);

        assertEquals(0.0, durationObserver.getDurationHours());
    }
}
