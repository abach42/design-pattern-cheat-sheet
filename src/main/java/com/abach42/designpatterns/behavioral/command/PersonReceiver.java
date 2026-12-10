package com.abach42.designpatterns.behavioral.command;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * Receiver: knows how to carry out the operations behind a request. It knows nothing about commands.
 */
public class PersonReceiver {

    private final Map<Long, Person> persons = new LinkedHashMap<>();
    private long lastId = 0L;

    public Person createPerson(String name, int age) {
        lastId++;
        Person person = new Person(lastId, name, age);
        persons.put(lastId, person);
        return person;
    }

    public Person getPerson(long id) {
        requireExisting(id);
        return persons.get(id);
    }

    public void updatePerson(Person person) {
        long id = person.id();
        requireExisting(id);
        persons.put(id, person);
    }

    public void deletePerson(long id) {
        requireExisting(id);
        persons.remove(id);
    }

    // puts a deleted person back with its old id
    public void restorePerson(Person person) {
        long id = person.id();
        persons.put(id, person);
    }

    public List<Person> getPersons() {
        Collection<Person> values = persons.values();
        return List.copyOf(values);
    }

    private void requireExisting(long id) {
        if (!persons.containsKey(id)) {
            throw new NoSuchElementException("No person with Id " + id);
        }
    }
}
