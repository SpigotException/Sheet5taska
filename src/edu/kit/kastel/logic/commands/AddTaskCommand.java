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
        if (args.length < 2 || args.length > 4) {
            throw new CommandException("Invalid argument length");
        }

        String name = getArgument(args, 1);
        Task task = new Task(taskManager.getMaxIdOfTasks() + 1, name);

        if (args.length == 3) {
            String arg2 = getArgument(args, 2);
            Priority prio = Priority.getPriorityFromString(arg2);

            if (prio != null) {
                task.setPriority(prio);
            } else if (taskManager.isValidDateFormat(arg2)) {
                task.setDate(LocalDate.parse(arg2));
            } else {
                throw new CommandException("Invalid date format or priority: " + arg2);
            }
        } else if (args.length == 4) {
            String arg2 = getArgument(args, 2);
            String arg3 = getArgument(args, 3);

            Priority prio = Priority.getPriorityFromString(arg2);
            if (prio == null) {
                if (taskManager.isValidDateFormat(arg2)) {
                    throw new CommandException("Priority specified twice or invalid order (Priority must come before Date)");
                }
                throw new CommandException("Invalid priority: " + arg2);
            }
            task.setPriority(prio);

            if (taskManager.isValidDateFormat(arg3)) {
                task.setDate(LocalDate.parse(arg3));
            } else {
                throw new CommandException("Invalid date format: " + arg3);
            }
        }

        taskManager.addTask(task, task.getId());
        return String.format(SUCCESS_MESSAGE, task.getId(), task.getName());
    }
}