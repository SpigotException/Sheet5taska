package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.logic.tasks.Task;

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
     * Prüft auf exakte Länge der Argumente. Wirft Fehler wenn ungleich.
     *
     * @param args           the args
     * @param expectedLength the expected length
     * @throws CommandException the command exception
     */
    protected void checkExactArgumentLength(String[] args, int expectedLength) throws CommandException {
        if (args == null || args.length != expectedLength) {
            throw new CommandException("Invalid argument length");
        }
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
     * Filtert Unteraufgaben heraus, wenn deren Eltern (oder Großeltern) bereits in der Liste sind.
     *
     * @param tasks the tasks
     * @return the list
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
            if (!ancestorInList) {
                result.add(task);
            }
        }
        return result;
    }
}