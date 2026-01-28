package edu.kit.kastel.io;

import edu.kit.kastel.TaskManager;
import edu.kit.kastel.logic.tasks.Priority;
import edu.kit.kastel.logic.tasks.Task;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

/**
 * The type Console task formatter.
 *
 * @author urqwq
 */
public class ConsoleTaskFormatter implements TaskFormatter {

    private final TaskManager taskManager;

    /**
     * Instantiates a new Console task formatter.
     *
     * @param taskManager the task manager
     */
    public ConsoleTaskFormatter(TaskManager taskManager) {
        this.taskManager = taskManager;
    }

    @Override
    public String format(Task task) {
        return format(task, 0, false);
    }

    @Override
    public String format(Task task, int depth, boolean hideCompleted) {
        StringBuilder sb = new StringBuilder();

        sb.append("  ".repeat(depth));
        sb.append("- ");
        sb.append(task.isDone() ? "[x] " : "[ ] ");
        sb.append(task.getName());

        if (task.getPriority() != Priority.NO) {
            sb.append(" [").append(task.getPriority()).append("]");
        }

        boolean hasTags = !task.getTags().isEmpty();
        boolean hasDate = task.getDate() != null;
        if (hasTags || hasDate) {
            sb.append(":");
        }

        if (hasTags) {
            TreeSet<String> sortedTags = new TreeSet<>(task.getTags());
            sb.append(" (").append(String.join(", ", sortedTags)).append(")");
        }

        if (hasDate) {
            sb.append(" --> ").append(task.getDate());
        }

        List<Task> sortedSubtasks = new ArrayList<>(task.getSubTasks());

        sortedSubtasks.sort(Comparator.comparing(Task::getPriority)
                .thenComparingInt(Task::getId));

        for (Task child : sortedSubtasks) {
            if (taskManager != null && taskManager.getTask(child.getId()) == null) {
                continue;
            }

            if (hideCompleted) {
                if (child.isDone() && !hasOpenDescendant(child)) {
                    continue;
                }
            }
            sb.append(System.lineSeparator());
            sb.append(this.format(child, depth + 1, hideCompleted));
        }

        return sb.toString();
    }

    @Override
    public String formatList(java.util.List<Task> tasks, boolean hideCompleted) {
        StringBuilder result = new StringBuilder();
        boolean first = true;

        for (Task task : tasks) {
            if (!first) {
                result.append(System.lineSeparator());
            }
            result.append(this.format(task, 0, hideCompleted));
            first = false;
        }
        return result.toString();
    }

    private boolean hasOpenDescendant(Task task) {
        if (taskManager != null && taskManager.getTask(task.getId()) == null) {
            return false;
        }
        for (Task child : task.getSubTasks()) {
            if (taskManager != null && taskManager.getTask(child.getId()) == null) {
                continue;
            }
            if (!child.isDone()) {
                return true;
            }
            if (hasOpenDescendant(child)) {
                return true;
            }
        }
        return false;
    }
}