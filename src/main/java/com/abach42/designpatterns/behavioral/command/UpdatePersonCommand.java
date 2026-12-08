package com.abach42.designpatterns.behavioral.command;

public class UpdatePersonCommand implements Command {

    private final PersonReceiver receiver;
    private final Person person;
    private Person previous;

    public UpdatePersonCommand(PersonReceiver receiver, Person person) {
        this.receiver = receiver;
        this.person = person;
    }

    @Override
    public void execute() {
        if (person.id() == null) {
            throw new IllegalArgumentException("Person needs an Id to be updated");
        }
        previous = receiver.getPerson(person.id());
        receiver.updatePerson(person);
    }

    @Override
    public void undo() {
        receiver.updatePerson(previous);
    }
}
