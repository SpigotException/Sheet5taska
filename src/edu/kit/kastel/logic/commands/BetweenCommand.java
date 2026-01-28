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
 * The type Between command.
 *
 * @author urqwq
 */
public class BetweenCommand extends Command {
    private static final String COMMAND_NAME = "between";
    private final TaskFormatter formatter;

    /**
     * Instantiates a new Between command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     * @param formatter      the formatter
     */
    public BetweenCommand(CommandHandler commandHandler, TaskManager taskManager, TaskFormatter formatter) {
        super(commandHandler, taskManager, COMMAND_NAME);
        this.formatter = formatter;
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        checkExactArgumentLength(args, 3);
        if (hasValidArgumentLength(args, 2)) {
            if (taskManager.isValidDateFormat(getArgument(args, 1))
                    && taskManager.isValidDateFormat(getArgument(args, 2))) {

                LocalDate startDate = LocalDate.parse(getArgument(args, 1));
                LocalDate endDate = LocalDate.parse(getArgument(args, 2));

                List<Task> taskBetweenDates = new ArrayList<>();
                for (Task currentTask : taskManager.getAllTasks()) {
                    LocalDate taskDate = currentTask.getDate();

                    if (taskDate != null && !taskDate.isBefore(startDate) && !taskDate.isAfter(endDate)) {
                        taskBetweenDates.add(currentTask);
                    }
                }

                taskBetweenDates = filterSubtasksIfParentPresent(taskBetweenDates);

                taskBetweenDates.sort(Comparator.comparing(Task::getPriority)
                        .thenComparingInt(Task::getId));
                return formatter.formatList(taskBetweenDates, false);
            }
        } else {
            throw new CommandException("Invalid arguments");
        }
        return null;
    }
}