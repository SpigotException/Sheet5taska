package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.io.TaskFormatter;
import edu.kit.kastel.logic.tasks.Task;
import edu.kit.kastel.logic.tasks.TaskList;

import java.util.ArrayList;
import java.util.List;

/**
 * The type List command.
 *
 * @author urqwq
 */
public class ListCommand extends Command {
    private static final String COMMAND_NAME = "list";
    private final TaskFormatter formatter;

    /**
     * Instantiates a new List command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     * @param formatter      the formatter
     */
    public ListCommand(CommandHandler commandHandler, TaskManager taskManager, TaskFormatter formatter) {
        super(commandHandler, taskManager, COMMAND_NAME);
        this.formatter = formatter;
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        checkExactArgumentLength(args, 2);
        if (!hasValidArgumentLength(args, 2)) {
            throw new CommandException("Invalid argument length");
        }

        String listName = getArgument(args, 1);
        TaskList list = taskManager.getList(listName);

        if (list == null) {
            throw new CommandException("List not found");
        }

        List<Task> activeTasksInList = new ArrayList<>();
        for (Task currentTask : list.getTasks()) {
            if (taskManager.getTask(currentTask.getId()) != null) {
                activeTasksInList.add(currentTask);
            }
        }

        activeTasksInList = filterSubtasksIfParentPresent(activeTasksInList);

        return formatter.formatList(activeTasksInList, false);
    }
}