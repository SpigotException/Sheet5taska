package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.logic.tasks.Task;
import edu.kit.kastel.logic.tasks.TaskList;

/**
 * The type Tag command.
 *
 * @author urqwq
 */
public class TagCommand extends Command {
    private static final String COMMAND_NAME = "tag";
    private static final String SUCCESS_MESSAGE = "tagged %s with %s";

    /**
     * Instantiates a new Tag command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     */
    public TagCommand(CommandHandler commandHandler, TaskManager taskManager) {
        super(commandHandler, taskManager, COMMAND_NAME);
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        if (!hasValidArgumentLength(args, 3)) {
            throw new CommandException("Invalid argument length");
        }

        String nameOfTagOrList = getArgument(args, 1);
        String tag = getArgument(args, 2);

        if (nameOfTagOrList.matches("-?\\d+")) {
            int taskID = Integer.parseInt(nameOfTagOrList);
            Task task = taskManager.getTask(taskID);
            if (task == null) {
                throw new CommandException("Task not found");
            }
            task.addTags(tag);
            return String.format(SUCCESS_MESSAGE, task.getName(), tag);
        } else {
            TaskList taskList = taskManager.getList(nameOfTagOrList);
            if (taskList == null) {
                throw new CommandException("List not found");
            }
            
            // Tag all tasks in the list
            for (Task task : taskList.getTasks()) {
                if (taskManager.getTask(task.getId()) != null) {
                    task.addTags(tag);
                }
            }
            
            return String.format(SUCCESS_MESSAGE, nameOfTagOrList, tag);
        }
    }
}
