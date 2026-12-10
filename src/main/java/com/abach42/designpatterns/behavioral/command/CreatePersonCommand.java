package com.abach42.designpatterns.behavioral.command;

public class CreatePersonCommand implements Command {

    private final PersonReceiver receiver;
    private final String name;
    private final int age;
    private Person created;

    public CreatePersonCommand(PersonReceiver receiver, String name, int age) {
        this.receiver = receiver;
        this.name = name;
        this.age = age;
    }

    @Override
    public void execute() {
        created = receiver.createPerson(name, age);
    }

    @Override
    public void undo() {
        long id = created.id();
        receiver.deletePerson(id);
    }
}
