package edu.kit.kastel.io;

import edu.kit.kastel.logic.tasks.Task;

/**
 * The interface Task formatter.
 *
 * @author urqwq
 *
 */
public interface TaskFormatter {
    /**
     * Format string.
     *
     * @param task the task
     * @return the string
     */
    String format(Task task);

    /**
     * Format string.
     *
     * @param task          the task
     * @param depth         the depth
     * @param hideCompleted the hide completed
     * @return the string
     */
    String format(Task task, int depth, boolean hideCompleted);

    /**
     * Format list string.
     *
     * @param tasks         the tasks
     * @param hideCompleted the hide completed
     * @return the string
     */
    String formatList(java.util.List<Task> tasks, boolean hideCompleted);
}