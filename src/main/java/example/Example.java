package example;

import Redis.Command;
import Redis.CommandEnum;
import Redis.CommandFactory;

import java.util.Scanner;

public class Example {
    public static void main(String[] args) {
        Command command;
        while (true){
            Scanner kb = new Scanner(System.in);
            String com = kb.next();
            if (com.equals(CommandEnum.GET.value)){
                command = CommandFactory.getCommand(CommandEnum.GET);
                command.execute();
            }
            if (com.equals(CommandEnum.PUT.value)){
                command = CommandFactory.getCommand(CommandEnum.PUT);
                command.execute();
            }
            if (com.equals(CommandEnum.KEYS.value)){
                command = CommandFactory.getCommand(CommandEnum.KEYS);
                command.execute();
            }
            if (com.equals(CommandEnum.DELETE.value)){
                command = CommandFactory.getCommand(CommandEnum.DELETE);
                command.execute();
            }
            if (com.equals(CommandEnum.SEARCH.value)){
                command = CommandFactory.getCommand(CommandEnum.SEARCH);
                command.execute();
            }
            if (com.equals(CommandEnum.EXIT.value)){
                break;
            }
        }
    }
}
