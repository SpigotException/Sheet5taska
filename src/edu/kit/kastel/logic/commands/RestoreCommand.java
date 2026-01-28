package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.logic.tasks.Task;

import java.util.List;

/**
 * The type Restore command.
 *
 * @author urqwq
 */
public class RestoreCommand extends Command {
    private static final String COMMAND_NAME = "restore";
    private static final String SUCCESS_MESSAGE = "restored %s and %d subtasks";

    /**
     * Instantiates a new Restore command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     */
    public RestoreCommand(CommandHandler commandHandler, TaskManager taskManager) {
        super(commandHandler, taskManager, COMMAND_NAME);
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        if (!hasValidArgumentLength(args, 2)) {
            throw new CommandException("Invalid argument length");
        }

        String idString = getArgument(args, 1);
        
        // Check if argument is actually a number (task ID)
        if (!idString.matches("-?\\d+")) {
            throw new CommandException("Invalid task ID");
        }

        int id;
        try {
            id = Integer.parseInt(idString);
        } catch (NumberFormatException e) {
            throw new CommandException("Id is not a number");
        }

        Task task = taskManager.getTaskFromBin(id);
        if (task == null) {
            throw new CommandException("Task not found in recycle bin");
        }

        String name = task.getName();
        int count = countRestoredSubtasks(task);

        restoreRecursively(task);

        return String.format(SUCCESS_MESSAGE, name, count);
    }

    private void restoreRecursively(Task task) {
        List<Task> allSubTasks = task.getSubTasks();
        for (Task sub : allSubTasks) {
            restoreRecursively(sub);
        }

        if (taskManager.getTaskFromBin(task.getId()) != null) {
            taskManager.restoreTask(task.getId());
        }
    }

    /**
     * Counts the number of subtasks that are currently in the recycle bin.
     *
     * @param task the task to check subtasks for
     * @return the count of subtasks in the bin
     */
    private int countRestoredSubtasks(Task task) {
        int count = 0;
        for (Task sub : task.getSubTasks()) {
            if (taskManager.getTaskFromBin(sub.getId()) != null) {
                count++;
            }
            count += countRestoredSubtasks(sub);
        }
        return count;
    }
}
