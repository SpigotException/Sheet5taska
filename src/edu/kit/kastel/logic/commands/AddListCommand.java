
package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.logic.tasks.TaskList;

/**
 * The type Add list command.
 *
 * @author urqwq
 */
public class AddListCommand extends Command {
    private static final String COMMAND_NAME = "add-list";
    private static final String SUCCESS_MESSAGE = "added %s";

    /**
     * Instantiates a new Add list command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     */
    public AddListCommand(CommandHandler commandHandler, TaskManager taskManager) {
        super(commandHandler, taskManager, COMMAND_NAME);
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        if (!hasValidArgumentLength(args, 2)) {
            throw new CommandException("Invalid argument length");
        }
        String name = getArgument(args, 1);

        // FIX: Validate list name format (only letters permitted)
        if (!name.matches("[a-zA-Z]+")) {
            throw new CommandException("Invalid list name. Only letters allowed.");
        }

        if (taskManager.getList(name) != null) {
            throw new CommandException("List already exists");
        }

        TaskList taskList = new TaskList(name);
        taskManager.addList(taskList, name);

        return String.format(SUCCESS_MESSAGE, taskList.getName());
    }

}