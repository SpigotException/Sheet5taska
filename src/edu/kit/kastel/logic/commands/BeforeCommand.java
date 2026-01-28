package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.io.TaskFormatter;
import edu.kit.kastel.logic.tasks.Task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * The type Before command.
 *
 * @author urqwq
 */
public class BeforeCommand extends Command {
    private static final String COMMAND_NAME = "before";
    private final TaskFormatter formatter;

    /**
     * Instantiates a new Before command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     * @param formatter      the formatter
     */
    public BeforeCommand(CommandHandler commandHandler, TaskManager taskManager, TaskFormatter formatter) {
        super(commandHandler, taskManager, COMMAND_NAME);
        this.formatter = formatter;
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        checkExactArgumentLength(args, 2);
        if (hasValidArgumentLength(args, 1)) {
            if (taskManager.isValidDateFormat(getArgument(args, 1))) {
                LocalDate endDate = LocalDate.parse(getArgument(args, 1));

                List<Task> tasksBefore = new ArrayList<>();
                for (Task currentTask : taskManager.getAllTasks()) {
                    LocalDate taskDate = currentTask.getDate();
                    if (taskDate != null && !taskDate.isAfter(endDate)) {
                        tasksBefore.add(currentTask);
                    }
                }

                tasksBefore = filterSubtasksIfParentPresent(tasksBefore);

                tasksBefore.sort(Comparator.comparing(Task::getPriority)
                        .thenComparingInt(Task::getId));
                return formatter.formatList(tasksBefore, false);
            }
        } else {
            throw new CommandException("Invalid arguments");
        }
        return null;
    }
}