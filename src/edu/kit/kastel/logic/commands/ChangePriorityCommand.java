package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.logic.tasks.Priority;
import edu.kit.kastel.logic.tasks.Task;

/**
 * The type Change priority command.
 *
 * @author urqwq
 *
 */
public class ChangePriorityCommand extends Command {
    private static final String COMMAND_NAME = "change-priority";
    private static final String SUCCESS_MESSAGE = "changed %s to %s";

    /**
     * Instantiates a new Change priority command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     */
    public ChangePriorityCommand(CommandHandler commandHandler, TaskManager taskManager) {
        super(commandHandler, taskManager, COMMAND_NAME);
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

        String priorityString = getArgument(args, 2);
        if (priorityString == null) {
            task.setPriority(Priority.NO);
            return String.format(SUCCESS_MESSAGE, task.getName(), "NONE");
        } else {
            Priority priority = Priority.getPriorityFromString(priorityString);
            task.setPriority(priority);
            return String.format(SUCCESS_MESSAGE, task.getName(), priority);
        }
    }
}