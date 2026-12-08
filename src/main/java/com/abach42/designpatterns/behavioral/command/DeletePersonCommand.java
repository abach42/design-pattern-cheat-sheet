package com.abach42.designpatterns.behavioral.command;

public class DeletePersonCommand implements Command {

    private final PersonReceiver receiver;
    private final long id;
    private Person deleted;

    public DeletePersonCommand(PersonReceiver receiver, long id) {
        this.receiver = receiver;
        this.id = id;
    }

    @Override
    public void execute() {
        deleted = receiver.getPerson(id);
        receiver.deletePerson(id);
    }

    @Override
    public void undo() {
        receiver.restorePerson(deleted);
    }
}
