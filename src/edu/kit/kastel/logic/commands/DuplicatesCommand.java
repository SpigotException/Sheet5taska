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
import java.util.stream.Collectors;

/**
 * The type Duplicates command.
 *
 * @author urqwq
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

    /**
     * execute teh command.
     * @param args the args.
     * @return the export string.
     * @throws CommandException message.
     */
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

        String idString = sortedIds.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));

        return String.format(SUCCESS_MESSAGE, sortedIds.size(), idString);
    }

    /**
     * hallo.
     * @param t1 ew.
     * @param t2 wewewew.
     * @return ererere.
     */
    private boolean isDuplicate(Task t1, Task t2) {
        if (!t1.getName().equals(t2.getName())) {
            return false;
        }
        LocalDate d1 = t1.getDate();
        LocalDate d2 = t2.getDate();

        if (d1 != null && d2 != null) {
            return d1.equals(d2);
        }
        return true;
    }
}