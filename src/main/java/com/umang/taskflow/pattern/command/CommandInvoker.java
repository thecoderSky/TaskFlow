package com.umang.taskflow.pattern.command;

public class CommandInvoker {

    public void execute(Command command) {
        command.execute();
    }

}