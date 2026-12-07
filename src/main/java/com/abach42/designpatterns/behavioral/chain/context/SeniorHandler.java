package com.abach42.designpatterns.behavioral.chain.context;

public class SeniorHandler extends AbstractHandler {

    @Override
    public String handle(Member member) {
        return "senior";
    }
}
