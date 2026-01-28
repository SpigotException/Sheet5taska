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
 * The type Upcoming command.
 *
 * @author urqwq
 */
public class UpcomingCommand extends Command {
    private static final String COMMAND_NAME = "upcoming";
    private final TaskFormatter formatter;

    /**
     * Instantiates a new Upcoming command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     * @param formatter      the formatter
     */
    public UpcomingCommand(CommandHandler commandHandler, TaskManager taskManager, TaskFormatter formatter) {
        super(commandHandler, taskManager, COMMAND_NAME);
        this.formatter = formatter;
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        if (hasValidArgumentLength(args, 1)) {
            if (taskManager.isValidDateFormat(getArgument(args, 1))) {
                LocalDate startDate = LocalDate.parse(getArgument(args, 1));
                LocalDate endDate = startDate.plusDays(6);

                List<Task> tasksInTheNextWeek = new ArrayList<>();

                for (Task currentTask : taskManager.getAllTasks()) {
                    LocalDate taskDate = currentTask.getDate();
                    if (taskDate != null && !taskDate.isBefore(startDate) && !taskDate.isAfter(endDate)) {
                        tasksInTheNextWeek.add(currentTask);
                    }
                }

                tasksInTheNextWeek = filterSubtasksIfParentPresent(tasksInTheNextWeek);

                tasksInTheNextWeek.sort(Comparator.comparing(Task::getPriority)
                        .thenComparingInt(Task::getId));
                return formatter.formatList(tasksInTheNextWeek, false);
            }
        } else {
            throw new CommandException("Invalid arguments");
        }
        return null;
    }
}