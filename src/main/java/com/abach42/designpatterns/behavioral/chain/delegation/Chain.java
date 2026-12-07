package com.abach42.designpatterns.behavioral.chain.delegation;

import java.util.ArrayList;
import java.util.List;

public class Chain {

    private final List<Handler> handlers = new ArrayList<>();

    public Chain add(Handler handler) {
        handlers.add(handler);
        return this;
    }

    public List<Member> process(List<Member> members) {
        List<Member> result = members;
        for (Handler handler : handlers) {
            result = handler.handle(result);
        }

        return result;
    }
}
