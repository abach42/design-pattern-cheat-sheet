package com.abach42.designpatterns.behavioral.chain.delegation;

import java.util.Comparator;
import java.util.List;

public class SortByAgeHandler implements Handler {

    @Override
    public List<Member> handle(List<Member> members) {
        Comparator<Member> byAge = Comparator.comparingInt(Member::age);
        return members.stream()
                .sorted(byAge)
                .toList();
    }
}
