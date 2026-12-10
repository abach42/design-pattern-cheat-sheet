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
        String body = apiAdaptee.fetchJson();
        try (JsonReader reader = Json.createReader(new StringReader(body))) {
            JsonObject json = reader.readObject();
            int id = json.getInt("id");
            String name = json.getString("name");
            return new Person(id, name);
        }
    }
}
