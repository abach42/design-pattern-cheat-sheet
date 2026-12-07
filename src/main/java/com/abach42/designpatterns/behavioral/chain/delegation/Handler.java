package com.abach42.designpatterns.behavioral.chain.delegation;

import java.util.List;

public interface Handler {

    List<Member> handle(List<Member> members);
}
