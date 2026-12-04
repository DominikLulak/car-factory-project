package com.lulak.command;

public class CommandExecutor {

    public void runCommand(Command command){
        if(command == null){
            throw new IllegalArgumentException("Příkaz nesmí být null");
        }
        command.execute();
    }
}
