package com.abach42.designpatterns.behavioral.command;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

public class PersonInvoker {

    private final Queue<Command> commands = new ArrayDeque<>();
    private final Deque<Command> history = new ArrayDeque<>();

    public void addCommand(Command command) {
        commands.add(command);
    }

    // a failing command stays at the head of the queue
    public void runCommands() {
        while (!commands.isEmpty()) {
            Command command = commands.peek();
            command.execute();
            commands.poll();
            history.push(command);
        }
    }

    public void undoLast() {
        history.pop().undo();
    }
}
