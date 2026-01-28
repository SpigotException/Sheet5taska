package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.logic.tasks.Task;

import java.util.ArrayList;
import java.util.List;

/**
 * The type Delete command.
 *
 * @author urqwq
 */
public class DeleteCommand extends Command {
    private static final String COMMAND_NAME = "delete";
    private static final String SUCCESS_MESSAGE = "deleted %s and %d subtasks";

    /**
     * Instantiates a new Delete command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     */
    public DeleteCommand(CommandHandler commandHandler, TaskManager taskManager) {
        super(commandHandler, taskManager, COMMAND_NAME);
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        if (!hasValidArgumentLength(args, 2)) {
            throw new CommandException("Invalid argument length");
        }

        Task task = taskManager.getTaskByString(getArgument(args, 1));
        if (task == null) {
            throw new CommandException("Task not Found");
        }

        String name = task.getName();
        List<Task> tasksToDelete = new ArrayList<>(task.returnAllSubTasks());

        int count = 0;
        for (Task currentTask : tasksToDelete) {
            if (currentTask != task && taskManager.getTask(currentTask.getId()) != null) {
                count++;
            }
        }

        for (Task currentTask : tasksToDelete) {
            if (taskManager.getTask(currentTask.getId()) != null) {
                taskManager.deleteTask(currentTask.getId(), currentTask);
            }
        }

        return String.format(SUCCESS_MESSAGE, name, count);
    }
}