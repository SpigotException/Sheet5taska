package edu.kit.kastel.logic.commands;


import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;

import java.util.Objects;

/**
 * V4:
 * This will act as a base for all commands. It provides an easy way to add more commands to the program,
 * while also providing/enforcing all needed information that a command could have.
 * <p>
 * ### DISCLAIMER: ###
 * As stated in the Main class, this is not the only way of solving this problem. There are many solutions
 * on how to provide information of commands and how to simply add more.
 * The example solutions provided for the exercises may implement such a solution.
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
    /* This constructor has two major advantages.
     * First, passing the command handler to the command, allows the quit command to access
     * the command handler directly.
     * Second, each command can access the game without it being passed every time.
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

    // This method requires passing the game. The command therefore does not need to hold the reference.
    // Though the command handler needs to hold the reference to that object.
    // executeAdvanced is typically better to use.
    //public abstract void execute(TaskManager taskManager, String[] args);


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
}
