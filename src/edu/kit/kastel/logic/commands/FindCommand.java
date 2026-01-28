package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.io.TaskFormatter;
import edu.kit.kastel.logic.tasks.Task;

import java.util.ArrayList;
import java.util.List;

/**
 * The type Find command.
 *
 * @author urqwq
 */
public class FindCommand extends Command {
    private static final String COMMAND_NAME = "find";
    private final TaskFormatter formatter;

    /**
     * Instantiates a new Find command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     * @param formatter      the formatter
     */
    public FindCommand(CommandHandler commandHandler, TaskManager taskManager, TaskFormatter formatter) {
        super(commandHandler, taskManager, COMMAND_NAME);
        this.formatter = formatter;
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        checkExactArgumentLength(args, 2);
        List<Task> tasks = new ArrayList<>();
        if (hasValidArgumentLength(args, 1)) {
            String partOfName = getArgument(args, 1);
            for (Task task : taskManager.getAllTasks()) {
                if (task.getName().contains(partOfName)) {
                    tasks.add(task);
                }
            }
        } else {
            throw new CommandException("invalid args");
        }

        tasks = filterSubtasksIfParentPresent(tasks);

        tasks.sort(java.util.Comparator.comparing(Task::getPriority).thenComparingInt(Task::getId));

        return formatter.formatList(tasks, false);
    }
}
