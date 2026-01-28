package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.logic.tasks.Task; // Import hinzufügen!

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * The type Command.
 *
 * @author Programmieren-Team
 */
public abstract class Command {
    /**
     * The Command name.
     */
    protected final String commandName;
    /**
     * The Command handler.
     */
    protected final CommandHandler commandHandler;
    /**
     * The Task manager.
     */
    protected final TaskManager taskManager;

    /**
     * Instantiates a new Command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     * @param commandName    the command name
     */
    public Command(CommandHandler commandHandler, TaskManager taskManager, String commandName) {
        this.commandHandler = Objects.requireNonNull(commandHandler);
        this.taskManager = Objects.requireNonNull(taskManager);
        this.commandName = Objects.requireNonNull(commandName);
    }

    /**
     * Gets command name.
     *
     * @return the command name
     */
    public String getCommandName() {
        return commandName;
    }

    /**
     * Execute advanced string.
     *
     * @param args the args
     * @return the string
     * @throws CommandException the command exception
     */
    public abstract String executeAdvanced(String[] args) throws CommandException;

    /**
     * Has valid argument length boolean.
     *
     * @param args           the args
     * @param expectedLength the expected length
     * @return the boolean
     */
    protected boolean hasValidArgumentLength(String[] args, int expectedLength) {
        return args != null && args.length >= expectedLength;
    }

    /**
     * Gets argument.
     *
     * @param args  the args
     * @param index the index
     * @return the argument
     */
    protected String getArgument(String[] args, int index) {
        if (index < args.length) {
            return args[index];
        }
        return null;
    }

    /**
     * Filters out tasks whose parents (or ancestors) are already in the list.
     * This prevents double listing of subtasks.
     * Also filters out "orphan" tasks whose parents are not active in the task manager.
     *
     * @param tasks the list of tasks to filter
     * @return the filtered list
     */
    protected List<Task> filterSubtasksIfParentPresent(List<Task> tasks) {
        List<Task> result = new ArrayList<>();
        for (Task task : tasks) {
            boolean ancestorInList = false;
            Task parent = task.getParent();
            while (parent != null) {
                if (tasks.contains(parent)) {
                    ancestorInList = true;
                    break;
                }
                parent = parent.getParent();
            }

            boolean isOrphan = false;
            Task p = task.getParent();
            while (p != null) {
                if (taskManager.getTask(p.getId()) == null) {
                    isOrphan = true;
                    break;
                }
                p = p.getParent();
            }

            if (!ancestorInList && !isOrphan) {
                result.add(task);
            }
        }
        return result;
    }
}