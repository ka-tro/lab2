package controller;

import controller.command.*;
import utils.PagesHolder;
import utils.PathsHolder;

import java.util.HashMap;
import java.util.Map;

public class CommandHolder  {
    public static final String DELIMITER = ":";
    private static final String GET = "GET" + DELIMITER;
    private static final String POST = "POST" + DELIMITER;

    private final Map<String , Command> commands = new HashMap<>();

    public CommandHolder() {
        initCommands();
    }

    private void initCommands() {
        commands.put(GET + PathsHolder.READERS, new GetReaders());
        commands.put(GET + PathsHolder.ADD_READER, new GetReader());
        commands.put(GET + PathsHolder.EDIT_READER, new GetReader());

        commands.put(POST + PathsHolder.ADD_READER, new AddReader());
        commands.put(POST + PathsHolder.EDIT_READER, new EditReader());
        commands.put(GET + PathsHolder.DELETE_READER, new DeleteReader());
    }

    Command getCommand(String commandKey) {
        return commands.getOrDefault(commandKey, (req , resp)-> PagesHolder.PAGE_NOT_FOUND);
    }
}
