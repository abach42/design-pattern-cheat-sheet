package com.abach42.designpatterns.behavioral.chain.delegation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DelegationChainTest {

    private final List<Member> members = List.of(
            new Member("John", 50),
            new Member("Doe", 62),
            new Member("Marilyn", 32)
    );

    @Test
    @DisplayName("chain sorts members")
    void chainSortsMembers() {
        List<Member> result = new Chain()
                .add(new SortByAgeHandler())
                .process(members);

        assertEquals(List.of(
                new Member("Marilyn", 32),
                new Member("John", 50),
                new Member("Doe", 62)
        ), result);
    }

    @Test
    @DisplayName("chain filters and then sorts members")
    void chainFiltersAndSortsMembers() {
        List<Member> result = new Chain()
                .add(new FilterHandler(40))
                .add(new SortByAgeHandler())
                .process(members);

        assertEquals(List.of(
                new Member("John", 50),
                new Member("Doe", 62)
        ), result);
    }
}
