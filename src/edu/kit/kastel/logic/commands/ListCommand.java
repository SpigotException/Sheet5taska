package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.io.TaskFormatter;
import edu.kit.kastel.logic.tasks.Task;
import edu.kit.kastel.logic.tasks.TaskList;

import java.util.ArrayList;
import java.util.Comparator;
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
        if (args.length != 2) {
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

        activeTasksInList.sort(Comparator.comparing(Task::getPriority)
                .thenComparingInt(Task::getId));

        return formatter.formatList(activeTasksInList, false);
    }
}