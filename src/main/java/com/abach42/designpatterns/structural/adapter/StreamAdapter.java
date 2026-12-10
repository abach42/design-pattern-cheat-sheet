package com.abach42.designpatterns.structural.adapter;

public class StreamAdapter implements Target {

    private final StreamAdaptee streamAdaptee;

    public StreamAdapter(StreamAdaptee streamAdaptee) {
        this.streamAdaptee = streamAdaptee;
    }

    @Override
    public Person fetchPerson() {
        String line = streamAdaptee.fetchCsvLines()
                .findFirst()
                .orElseThrow();

        String[] columns = line.split(",", 2);
        String idColumn = columns[0].trim();
        int id = Integer.parseInt(idColumn);
        String name = columns[1].trim();
        return new Person(id, name);
    }
}
