package com.abach42.designpatterns.structural.proxy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ProxyTest {

    @Test
    @DisplayName("proxy creates the real subject on first use only")
    void proxyCreatesRealSubjectLazily() {
        AtomicInteger created = new AtomicInteger();

        Subject subject = new Proxy(() -> {
            created.incrementAndGet();
            return new RealSubject();
        });
        assertEquals(0, created.get());

        assertEquals("real data", subject.getData());
        assertEquals("real data", subject.getData());
        assertEquals(1, created.get());
    }
}
