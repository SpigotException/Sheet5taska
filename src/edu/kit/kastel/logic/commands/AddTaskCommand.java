package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.logic.tasks.Priority;
import edu.kit.kastel.logic.tasks.Task;

import java.time.LocalDate;

/**
 * The type Add task command.
 *
 * @author urqwq
 */
public class AddTaskCommand extends Command {
    private static final String COMMAND_NAME = "add";
    private static final String SUCCESS_MESSAGE = "added %d: %s";

    /**
     * Instantiates a new Add task command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     */
    public AddTaskCommand(CommandHandler commandHandler, TaskManager taskManager) {
        super(commandHandler, taskManager, COMMAND_NAME);
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        if (!hasValidArgumentLength(args, 2)) {
            throw new CommandException("Invalid argument length");
        }

        String name = getArgument(args, 1);
        Task task = new Task(taskManager.getMaxIdOfTasks() + 1, name);

        for (int i = 2; i < args.length; i++) {
            String currentArg = getArgument(args, i);

            Priority prio = Priority.getPriorityFromString(currentArg);
            if (prio != Priority.NO) {
                if (task.getPriority() != Priority.NO) {
                    throw new CommandException("Priority specified twice");
                }
                task.setPriority(prio);
                continue;
            }

            if (taskManager.isValidDateFormat(currentArg)) {
                if (task.getDate() != null) {
                    throw new CommandException("Date specified twice");
                }
                task.setDate(LocalDate.parse(currentArg));
                continue;
            }

            throw new CommandException("Invalid date format or argument: " + currentArg);
        }

        taskManager.addTask(task, task.getId());
        return String.format(SUCCESS_MESSAGE, task.getId(), task.getName());
    }
}