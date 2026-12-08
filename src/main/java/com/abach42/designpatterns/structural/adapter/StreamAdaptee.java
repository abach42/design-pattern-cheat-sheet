package com.abach42.designpatterns.structural.adapter;

import java.util.stream.Stream;

// existing source that delivers comma separated lines
@FunctionalInterface
public interface StreamAdaptee {

    Stream<String> fetchCsvLines();
}
