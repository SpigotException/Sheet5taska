package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.io.TaskFormatter;
import edu.kit.kastel.logic.tasks.Task;
import java.util.Comparator;

import java.util.ArrayList;
import java.util.List;

/**
 * The type Tagged with command.
 *
 * @author urqwq
 */
public class TaggedWithCommand extends Command {
    private static final String COMMAND_NAME = "tagged-with";
    private final TaskFormatter formatter;

    /**
     * Instantiates a new Tagged with command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     * @param formatter      the formatter
     */
    public TaggedWithCommand(CommandHandler commandHandler, TaskManager taskManager, TaskFormatter formatter) {
        super(commandHandler, taskManager, COMMAND_NAME);
        this.formatter = formatter;
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        if (args.length != 2) {
            throw new CommandException("Invalid argument length");
        }

        String tag = getArgument(args, 1);

        // FIX: Validate tag format matches definition in A.2
        if (!tag.matches("[a-zA-Z0-9]+")) {
            throw new CommandException("Invalid tag format");
        }

        List<Task> tasksTaggedWith = new ArrayList<>();
        for (Task task : taskManager.getAllTasks()) {
            if (task.getTags().contains(tag)) {
                tasksTaggedWith.add(task);
            }
        }

        tasksTaggedWith = filterSubtasksIfParentPresent(tasksTaggedWith);

        tasksTaggedWith.sort(Comparator.comparing(Task::getPriority)
                .thenComparingInt(Task::getId));

        return formatter.formatList(tasksTaggedWith, false);
    }
}