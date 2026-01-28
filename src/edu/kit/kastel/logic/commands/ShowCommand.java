package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.io.TaskFormatter;
import edu.kit.kastel.logic.tasks.Task;


/**
 * The type Show command.
 *
 * @author urqwq
 *
 */
public class ShowCommand extends Command {

    private static final String COMMAND_NAME = "show";
    private final TaskFormatter formatter;

    /**
     * Instantiates a new Show command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     * @param formatter      the formatter
     */
    public ShowCommand(CommandHandler commandHandler, TaskManager taskManager, TaskFormatter formatter) {
        super(commandHandler, taskManager, COMMAND_NAME);
        this.formatter = formatter;
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        if (!hasValidArgumentLength(args, 2)) {
            throw new CommandException("Invalid argument length");
        }

        Task task = taskManager.getTaskByString(getArgument(args, 1));

        if (task == null) {
            throw new CommandException("Task not found");
        }

        return formatter.format(task);
    }
}