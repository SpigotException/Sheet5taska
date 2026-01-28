
package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.logic.tasks.Task;
import edu.kit.kastel.logic.tasks.TaskList;

/**
 * The type Assign command.
 *
 * @author urqwq
 */
public class AssignCommand extends Command {
    private static final String COMMAND_NAME = "assign";
    private static final String SUCCESS_MESSAGE = "assigned %s to %s";

    /**
     * The Child task.
     */
    Task childTask;
    /**
     * The Target task.
     */
    Task targetTask;

    /**
     * Instantiates a new Assign command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     */
    public AssignCommand(CommandHandler commandHandler, TaskManager taskManager) {
        super(commandHandler, taskManager, COMMAND_NAME);
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        if (args.length != 3) {
            throw new CommandException("Invalid argument length");
        }

        String childIdStr = getArgument(args, 1);
        String targetStr = getArgument(args, 2);

        // FIX: Handle invalid number format for the first ID safely
        int childId;
        try {
            childId = Integer.parseInt(childIdStr);
        } catch (NumberFormatException e) {
            throw new CommandException("Child Id is not a number");
        }

        if (targetStr.matches("-?\\d+")) {
            int parentId = Integer.parseInt(targetStr);
            assignTaskToTask(childId, parentId);
            return String.format(SUCCESS_MESSAGE, childTask.getName(), targetTask.getName());
        } else {
            assignTaskToList(targetStr, childId);
            return String.format(SUCCESS_MESSAGE, childTask.getName(), targetStr);
        }
    }

    private void assignTaskToList(String listeName, int childId) throws CommandException {
        TaskList taskList = taskManager.getList(listeName);
        if (taskList == null) {
            throw new CommandException("List not found");
        }

        childTask = taskManager.getTask(childId);
        if (childTask == null) {
            throw new CommandException("Task not found");
        }

        if (taskList.getTasks().contains(childTask)) {
            throw new CommandException("Task already in list");
        }

        taskList.addTask(childTask);
    }

    private void assignTaskToTask(int childId, int parentId) throws CommandException {
        childTask = taskManager.getTask(childId);
        if (childTask == null) {
            throw new CommandException("Child task not found");
        }

        targetTask = taskManager.getTask(parentId);
        if (targetTask == null) {
            throw new CommandException("Parent task not found");
        }

        if (childId == parentId) {
            throw new CommandException("Cannot assign task to itself");
        }

        if (childTask.getParent() == targetTask) {
            throw new CommandException("Task is already a subtask of the parent");
        }

        targetTask.addSubtask(childTask);
    }
}
