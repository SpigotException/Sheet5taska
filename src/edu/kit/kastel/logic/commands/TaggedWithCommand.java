package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.io.TaskFormatter;
import edu.kit.kastel.logic.tasks.Task;
import edu.kit.kastel.logic.tasks.TaskList;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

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

        Set<Task> foundTasks = new HashSet<>();

        // 1. Suche in getaggten Listen
        for (TaskList list : taskManager.getTaskLists()) {
            if (list.getTags().contains(tag)) {
                for (Task task : list.getTasks()) {
                    // WICHTIG: Nur hinzufügen, wenn die Aufgabe auch existiert (nicht gelöscht ist)
                    if (taskManager.getTask(task.getId()) != null) {
                        foundTasks.add(task);
                    }
                }
            }
        }

        // 2. Suche in direkt getaggten Aufgaben
        for (Task task : taskManager.getAllTasks()) {
            if (task.getTags().contains(tag)) {
                foundTasks.add(task);
            }
        }

        List<Task> tasksTaggedWith = new ArrayList<>(foundTasks);

        tasksTaggedWith = filterSubtasksIfParentPresent(tasksTaggedWith);

        tasksTaggedWith.sort(Comparator.comparing(Task::getPriority)
                .thenComparingInt(Task::getId));

        return formatter.formatList(tasksTaggedWith, false);
    }
}