package com.abach42.designpatterns.behavioral.chain.delegation;

import java.util.Comparator;
import java.util.List;

public class SortByAgeHandler implements Handler {

    @Override
    public List<Member> handle(List<Member> members) {
        return members.stream()
                .sorted(Comparator.comparingInt(Member::age))
                .toList();
    }
}
