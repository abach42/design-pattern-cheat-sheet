package com.abach42.designpatterns.structural.adapter;

// existing API with an interface that does not fit the client
@FunctionalInterface
public interface ApiAdaptee {

    String fetchJson();
}
