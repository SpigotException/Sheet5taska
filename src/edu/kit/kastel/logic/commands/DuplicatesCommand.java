package edu.kit.kastel.logic.commands;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.io.CommandHandler;
import edu.kit.kastel.logic.tasks.Task;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * The type Duplicates command.
 *
 * @author urqwq
 *
 */
public class DuplicatesCommand extends Command {

    private static final String COMMAND_NAME = "duplicates";
    private static final String SUCCESS_MESSAGE = "Found %d duplicates: %s";

    /**
     * Instantiates a new Duplicates command.
     *
     * @param commandHandler the command handler
     * @param taskManager    the task manager
     */
    public DuplicatesCommand(CommandHandler commandHandler, TaskManager taskManager) {
        super(commandHandler, taskManager, COMMAND_NAME);
    }

    @Override
    public String executeAdvanced(String[] args) throws CommandException {
        if (!hasValidArgumentLength(args, 1)) {
            throw new CommandException("Invalid argument length");
        }

        List<Task> allTasks = new ArrayList<>(taskManager.getAllTasks());
        Set<Integer> tasksWithDuplicates = new HashSet<>();

        for (int i = 0; i < allTasks.size(); i++) {
            Task task1 = allTasks.get(i);

            for (int j = i + 1; j < allTasks.size(); j++) {
                Task task2 = allTasks.get(j);

                if (isDuplicate(task1, task2)) {
                    tasksWithDuplicates.add(task1.getId());
                    tasksWithDuplicates.add(task2.getId());
                }
            }
        }

        List<Integer> sortedIds = new ArrayList<>(tasksWithDuplicates);
        Collections.sort(sortedIds);

        String idString = "";
        for (int k = 0; k < sortedIds.size(); k++) {
            idString += sortedIds.get(k);
            if (k < sortedIds.size() - 1) {
                idString += ", ";
            }
        }

        return String.format(SUCCESS_MESSAGE, sortedIds.size(), idString);
    }

    private boolean isDuplicate(Task firstTask, Task comparatorTask) {
        if (!firstTask.getName().equals(comparatorTask.getName())) {
            return false;
        }

        LocalDate firstTaskDate = firstTask.getDate();
        LocalDate comparatorTaskDate = comparatorTask.getDate();

        if (firstTaskDate != null && comparatorTaskDate != null) {
            return firstTaskDate.equals(comparatorTaskDate);
        }

        return true;
    }
}