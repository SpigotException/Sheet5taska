package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;

public class QuitCommand extends Command{
    private static final String COMMAND_NAME = "Quit";
    /**
     * Instantiates a new Command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     */

    public QuitCommand(CommandHandler commandHandler, TaskManager taskManager) {
        super(commandHandler, taskManager, COMMAND_NAME);
    }

    /**
     * Execute advanced string.
     *
     * @param args the args
     * @return the string
     * @throws CommandException the command exception
     */
    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        this.commandHandler.quit();
        return null;
    }
}
