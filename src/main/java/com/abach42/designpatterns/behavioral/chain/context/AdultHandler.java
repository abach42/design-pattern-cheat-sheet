package com.abach42.designpatterns.behavioral.chain.context;

public class AdultHandler extends AbstractHandler {

    private static final int SENIOR_AGE = 65;

    @Override
    public String handle(Member member) {
        if (member.age() < SENIOR_AGE) {
            return "adult";
        }

        return handleNext(member);
    }
}
