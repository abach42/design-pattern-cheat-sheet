package com.abach42.designpatterns.behavioral.chain.context;

public class JuniorHandler extends AbstractHandler {

    private static final int ADULT_AGE = 18;

    @Override
    public String handle(Member member) {
        if (member.age() < ADULT_AGE) {
            return "junior";
        }

        return handleNext(member);
    }
}
