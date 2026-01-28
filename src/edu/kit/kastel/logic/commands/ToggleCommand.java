
package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.logic.tasks.Task;

/**
 * The type Toggle command.
 *
 * @author urqwq
 */
public class ToggleCommand extends Command {
    private static final String COMMAND_NAME = "toggle";
    private static final String SUCCESS_MESSAGE = "toggled %s and %d subtasks";

    /**
     * Instantiates a new Toggle command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     */
    public ToggleCommand(CommandHandler commandHandler, TaskManager taskManager) {
        super(commandHandler, taskManager, COMMAND_NAME);
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        // FIX: Strict check for exactly 2 arguments
        if (args.length != 2) {
            throw new CommandException("Invalid argument length");
        }

        Task task = taskManager.getTaskByString(getArgument(args, 1));
        if (task == null) {
            throw new CommandException("Task not found");
        }

        boolean newStatus = !task.isDone();
        int affectedSubtasks = toggleActiveRecursively(task, newStatus) - 1;

        return String.format(SUCCESS_MESSAGE, task.getName(), affectedSubtasks);
    }

    private int toggleActiveRecursively(Task task, boolean status) {
        task.setDone(status);
        int count = 1;
        for (Task child : task.getSubTasks()) {
            if (taskManager.getTask(child.getId()) != null) {
                count += toggleActiveRecursively(child, status);
            }
        }
        return count;
    }
}
