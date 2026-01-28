
package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.io.TaskFormatter;
import edu.kit.kastel.logic.tasks.Task;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * The type Todo command.
 *
 * @author urqwq
 */
public class TodoCommand extends Command {
    private static final String COMMAND_NAME = "todo";
    private final TaskFormatter formatter;

    /**
     * Instantiates a new Todo command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     * @param formatter      the formatter
     */
    public TodoCommand(CommandHandler commandHandler, TaskManager taskManager, TaskFormatter formatter) {
        super(commandHandler, taskManager, COMMAND_NAME);
        this.formatter = formatter;
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        // FIX: Strict check for exactly 1 argument (just the command itself)
        if (args.length != 1) {
            throw new CommandException("Invalid argument length");
        }

        List<Task> allParents = taskManager.getAllParentTask();
        List<Task> tasksToShow = new ArrayList<>();

        for (Task task : allParents) {
            if (!task.isDone()) {
                tasksToShow.add(task);
            }
        }

        tasksToShow.sort(Comparator.comparing(Task::getPriority)
                .thenComparingInt(Task::getId));


        return formatter.formatList(tasksToShow, true);
    }
}
