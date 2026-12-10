package com.abach42.designpatterns.behavioral.chain.context;

public abstract class AbstractHandler {

    private AbstractHandler next;

    public static AbstractHandler initializeChain(AbstractHandler firstHandler,
            AbstractHandler... moreHandlers) {
        AbstractHandler handler = firstHandler;
        for (AbstractHandler nextHandler : moreHandlers) {
            handler.next = nextHandler;
            handler = nextHandler;
        }

        return firstHandler;
    }

    // each handler either handles the request or passes it on
    public abstract String handle(Member member);

    protected String handleNext(Member member) {
        if (next == null) {
            String name = member.name();
            throw new IllegalStateException("no handler for " + name);
        }

        return next.handle(member);
    }
}
