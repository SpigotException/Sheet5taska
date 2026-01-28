package edu.kit.kastel.io;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.logic.commands.AddListCommand;
import edu.kit.kastel.logic.commands.AddTaskCommand;
import edu.kit.kastel.logic.commands.AssignCommand;
import edu.kit.kastel.logic.commands.BeforeCommand;
import edu.kit.kastel.logic.commands.BetweenCommand;
import edu.kit.kastel.logic.commands.ChangeDateCommand;
import edu.kit.kastel.logic.commands.ChangePriorityCommand;
import edu.kit.kastel.logic.commands.Command;
import edu.kit.kastel.logic.commands.CommandException;
import edu.kit.kastel.logic.commands.DeleteCommand;
import edu.kit.kastel.logic.commands.DuplicatesCommand;
import edu.kit.kastel.logic.commands.FindCommand;
import edu.kit.kastel.logic.commands.ListCommand;
import edu.kit.kastel.logic.commands.RestoreCommand;
import edu.kit.kastel.logic.commands.ShowCommand;
import edu.kit.kastel.logic.commands.TagCommand;
import edu.kit.kastel.logic.commands.TaggedWithCommand;
import edu.kit.kastel.logic.commands.TodoCommand;
import edu.kit.kastel.logic.commands.ToggleCommand;
import edu.kit.kastel.logic.commands.UpcomingCommand;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Scanner;

/**
 * The type Command handler.
 *
 * @author urqwq
 */
public class CommandHandler {

    private final TaskManager taskManager;
    private final Map<String, Command> commands = new HashMap<>();
    private boolean quitting;

    /**
     * Instantiates a new Command handler.
     *
     * @param taskManager the task manager
     */
    public CommandHandler(TaskManager taskManager) {
        this.taskManager = Objects.requireNonNull(taskManager);
        initCommands();
        quitting = false;
    }

    private void initCommands() {
        TaskFormatter formatter = new ConsoleTaskFormatter(taskManager);

        addCommand(new AddTaskCommand(this, taskManager));
        addCommand(new AssignCommand(this, taskManager));
        addCommand(new AddListCommand(this, taskManager));
        addCommand(new TagCommand(this, taskManager));
        addCommand(new DeleteCommand(this, taskManager));
        addCommand(new RestoreCommand(this, taskManager));
        addCommand(new ToggleCommand(this, taskManager));
        addCommand(new ChangeDateCommand(this, taskManager));
        addCommand(new ChangePriorityCommand(this, taskManager));
        addCommand(new ShowCommand(this, taskManager, formatter));
        addCommand(new TodoCommand(this, taskManager, formatter));
        addCommand(new DuplicatesCommand(this, taskManager));
        addCommand(new BetweenCommand(this, taskManager, formatter));
        addCommand(new BeforeCommand(this, taskManager, formatter));
        addCommand(new FindCommand(this, taskManager, formatter));
        addCommand(new TaggedWithCommand(this, taskManager, formatter));
        addCommand(new ListCommand(this, taskManager, formatter));
        addCommand(new UpcomingCommand(this, taskManager, formatter));
    }

    private void addCommand(Command command) {
        this.commands.put(command.getCommandName(), command);
    }

    /**
     * Quit.
     */
    public void quit() {
        this.quitting = true;
    }

    /**
     * Handle input.
     */
    public void handleInput() {
        try (Scanner scanner = new Scanner(System.in)) {
            while (!quitting && scanner.hasNextLine()) {
                String command = scanner.nextLine();
                if (command.trim().isEmpty()) {
                    continue;
                }
                String[] args = command.trim().split("\\s+");

                if (!commands.containsKey(args[0])) {
                    System.out.println("ERROR: Unknown command: " + args[0]);
                    continue;
                }

                if (args[0].equals("quit")) {
                    quit();
                    continue;
                }

                try {
                    String result = commands.get(args[0]).executeAdvanced(args);
                    if (result != null && !result.isEmpty()) {
                        System.out.println(result);
                    }
                } catch (CommandException commandException) {
                    System.out.println("ERROR: " + commandException.getMessage());
                }
            }
        }
    }
}