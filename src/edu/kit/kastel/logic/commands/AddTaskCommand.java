package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.logic.tasks.Priority;
import edu.kit.kastel.logic.tasks.Task;

import java.time.LocalDate; // NEU

/**
 * The type Add task command.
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

        Task task = new Task(taskManager.getMaxIdOfTasks() + 1, args[1]);

        if (args.length > 2) {
            String arg2 = getArgument(args, 2);
            Priority prio = Priority.getPriorityFromString(arg2);

            if (prio != Priority.NO) {
                task.setPriority(prio);

                if (args.length > 3) {
                    String dateStr = getArgument(args, 3);
                    if (taskManager.isValidDateFormat(dateStr)) {
                        task.setDate(LocalDate.parse(dateStr));
                    } else {
                        throw new CommandException("Invalid date format");
                    }
                }
            } else {
                if (taskManager.isValidDateFormat(arg2)) {
                    task.setDate(LocalDate.parse(arg2));
                }
            }
        }

        taskManager.addTask(task, task.getId());
        return String.format(SUCCESS_MESSAGE, task.getId(), task.getName());
    }
}