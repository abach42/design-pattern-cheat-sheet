package com.abach42.designpatterns.behavioral.chain.delegation;

import java.util.List;

public class FilterHandler implements Handler {

    private final int minAge;

    public FilterHandler(int minAge) {
        this.minAge = minAge;
    }

    @Override
    public List<Member> handle(List<Member> members) {
        return members.stream()
                .filter(member -> member.age() >= minAge)
                .toList();
    }
}
