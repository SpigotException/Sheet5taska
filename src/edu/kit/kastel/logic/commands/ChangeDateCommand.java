package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.logic.tasks.Task;

import java.time.LocalDate;

/**
 * The type Change date command.
 *
 * @author urqwq
 *
 */
public class ChangeDateCommand extends Command {
    private static final String COMMAND_NAME = "change-date";
    private static final String SUCCESS_MESSAGE = "changed %s to %s";
    private static final String ERROR_MESSAGE = "invalid date format";

    /**
     * Instantiates a new Change date command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     */
    public ChangeDateCommand(CommandHandler commandHandler, TaskManager taskManager) {
        super(commandHandler, taskManager, COMMAND_NAME);
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        if (hasValidArgumentLength(args, 3)) {
            String idString = getArgument(args, 1);
            String dateString = getArgument(args, 2);
            Task task = taskManager.getTaskByString(idString);

            if (task == null) {
                throw new CommandException("Task not found");
            }

            if (taskManager.isValidDateFormat(dateString)) {
                task.setDate(LocalDate.parse(dateString));
                return String.format(SUCCESS_MESSAGE, task.getName(), dateString);
            } else {
                throw new CommandException(ERROR_MESSAGE);
            }
        } else {
            throw new CommandException("Invalid argument length");
        }
    }
}