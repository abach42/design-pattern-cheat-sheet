package com.abach42.designpatterns.behavioral.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CommandTest {

    private PersonInvoker invoker;
    private PersonReceiver receiver;

    @BeforeEach
    void setUp() {
        invoker = new PersonInvoker();
        receiver = new PersonReceiver();
    }

    @Test
    @DisplayName("create adds a person")
    void createsPerson() {
        invoker.addCommand(new CreatePersonCommand(receiver, "John", 62));
        invoker.runCommands();

        assertEquals(List.of(new Person(1L, "John", 62)), receiver.getPersons());
    }

    @Test
    @DisplayName("several creates give ascending ids")
    void createsPersonsWithAscendingIds() {
        invoker.addCommand(new CreatePersonCommand(receiver, "John", 62));
        invoker.addCommand(new CreatePersonCommand(receiver, "Peter", 43));
        invoker.addCommand(new CreatePersonCommand(receiver, "James", 21));
        invoker.runCommands();

        assertEquals(
                List.of(
                        new Person(1L, "John", 62),
                        new Person(2L, "Peter", 43),
                        new Person(3L, "James", 21)),
                receiver.getPersons());
    }

    @Test
    @DisplayName("update replaces a person in place")
    void updatesPersonInPlace() {
        invoker.addCommand(new CreatePersonCommand(receiver, "Saul", 62));
        invoker.addCommand(new CreatePersonCommand(receiver, "Peter", 43));
        invoker.addCommand(new UpdatePersonCommand(receiver, new Person(1L, "Paul", 34)));
        invoker.runCommands();

        assertEquals(
                List.of(new Person(1L, "Paul", 34), new Person(2L, "Peter", 43)),
                receiver.getPersons());
    }

    @Test
    @DisplayName("update of an unknown id throws")
    void updateOfUnknownIdFails() {
        invoker.addCommand(new UpdatePersonCommand(receiver, new Person(1L, "Paul", 34)));

        assertThrows(NoSuchElementException.class, invoker::runCommands);
    }

    @Test
    @DisplayName("ids stay unique after update and delete")
    void idsStayUniqueAfterUpdateAndDelete() {
        invoker.addCommand(new CreatePersonCommand(receiver, "John", 62));
        invoker.addCommand(new CreatePersonCommand(receiver, "Peter", 43));
        invoker.addCommand(new UpdatePersonCommand(receiver, new Person(1L, "Paul", 34)));
        invoker.addCommand(new DeletePersonCommand(receiver, 2L));
        invoker.addCommand(new CreatePersonCommand(receiver, "James", 21));
        invoker.runCommands();

        assertEquals(
                List.of(new Person(1L, "Paul", 34), new Person(3L, "James", 21)),
                receiver.getPersons());
    }

    @Test
    @DisplayName("delete removes a person")
    void deletesPerson() {
        invoker.addCommand(new CreatePersonCommand(receiver, "Peter", 62));
        invoker.addCommand(new DeletePersonCommand(receiver, 1L));
        invoker.runCommands();

        assertTrue(receiver.getPersons().isEmpty());
    }

    @Test
    @DisplayName("delete of an unknown id throws")
    void deleteOfUnknownIdFails() {
        invoker.addCommand(new DeletePersonCommand(receiver, 1L));

        assertThrows(NoSuchElementException.class, invoker::runCommands);
    }

    @Test
    @DisplayName("undo reverts the last commands step by step")
    void undoesLastCommands() {
        invoker.addCommand(new CreatePersonCommand(receiver, "John", 62));
        invoker.addCommand(new UpdatePersonCommand(receiver, new Person(1L, "Paul", 34)));
        invoker.addCommand(new DeletePersonCommand(receiver, 1L));
        invoker.runCommands();
        assertTrue(receiver.getPersons().isEmpty());

        invoker.undoLast();
        assertEquals(List.of(new Person(1L, "Paul", 34)), receiver.getPersons());

        invoker.undoLast();
        assertEquals(List.of(new Person(1L, "John", 62)), receiver.getPersons());

        invoker.undoLast();
        assertTrue(receiver.getPersons().isEmpty());
    }

    @Test
    @DisplayName("each command runs only once")
    void commandsRunOnlyOnce() {
        invoker.addCommand(new CreatePersonCommand(receiver, "John", 62));
        invoker.runCommands();
        invoker.runCommands();

        assertEquals(List.of(new Person(1L, "John", 62)), receiver.getPersons());
    }
}
