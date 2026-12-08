package com.abach42.designpatterns.structural.adapter;

import jakarta.json.Json;
import jakarta.json.JsonObject;
import jakarta.json.JsonReader;
import java.io.StringReader;

public class ApiAdapter implements Target {

    private final ApiAdaptee apiAdaptee;

    public ApiAdapter(ApiAdaptee apiAdaptee) {
        this.apiAdaptee = apiAdaptee;
    }

    @Override
    public Person fetchPerson() {
        try (JsonReader reader = Json.createReader(new StringReader(apiAdaptee.fetchJson()))) {
            JsonObject json = reader.readObject();
            return new Person(json.getInt("id"), json.getString("name"));
        }
    }
}
