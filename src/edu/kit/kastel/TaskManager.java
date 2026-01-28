package edu.kit.kastel;

import edu.kit.kastel.logic.commands.CommandException;
import edu.kit.kastel.logic.tasks.Task;
import edu.kit.kastel.logic.tasks.TaskList;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/**
 * The type Task manager.
 *
 * @author urqwq
 */
public class TaskManager {
    private HashMap<Integer, Task> allTasks = new HashMap<>();
    private HashMap<String, TaskList> allLists = new HashMap<>();
    private HashMap<Integer, Task> recycleBin = new HashMap<>();

    /**
     * Add task.
     *
     * @param task the task
     * @param id   the id
     */
    public void addTask(Task task, int id) {
        allTasks.put(id, task);
    }

    /**
     * Gets task from bin.
     *
     * @param id the id
     * @return the task from bin
     */
    public Task getTaskFromBin(int id) {
        return recycleBin.get(id);
    }

    /**
     * Restore task.
     *
     * @param id the id
     */
    public void restoreTask(int id) {
        Task task = recycleBin.get(id);
        if (task == null) {
            return;
        }

        Task parent = task.getParent();
        if (parent != null) {
            if (allTasks.containsKey(parent.getId())) {
                parent.addSubtask(task);
            } else if (recycleBin.containsKey(parent.getId())) {
                Task parentInBin = recycleBin.get(parent.getId());
                if (!parentInBin.getSubTasks().contains(task)) {
                    parentInBin.addSubtask(task);
                }
            } else {
                task.setParent(null);
            }
        }
        allTasks.put(task.getId(), task);
        recycleBin.remove(id);
    }

    /**
     * Delete task.
     *
     * @param id   the id
     * @param task the task
     */
    public void deleteTask(int id, Task task) {
        Task parent = task.getParent();
        if (parent != null) {
            if (allTasks.containsKey(parent.getId())) {
                parent.removeSubtask(task);
            } else if (recycleBin.containsKey(parent.getId())) {
                // WICHTIG: Auch aus Parent entfernen, wenn dieser schon im Müll ist
                recycleBin.get(parent.getId()).removeSubtask(task);
            }
        }
        recycleBin.put(id, task);
        allTasks.remove(id);
    }

    /**
     * Gets max id of tasks.
     *
     * @return the max id of tasks
     */
    public int getMaxIdOfTasks() {
        if (allTasks.isEmpty()) {
            return 0;
        }
        return Collections.max(allTasks.keySet());
    }

    /**
     * Add list.
     *
     * @param taskList the task list
     * @param name     the name
     */
    public void addList(TaskList taskList, String name) {
        allLists.put(name, taskList);
    }

    /**
     * Gets task.
     *
     * @param id the id
     * @return the task
     */
    public Task getTask(int id) {
        return allTasks.get(id);
    }

    /**
     * Gets task by string.
     *
     * @param taskIdAsString the task id as string
     * @return the task by string
     * @throws CommandException the command exception
     */
    public Task getTaskByString(String taskIdAsString) throws CommandException {
        try {
            int taskId = Integer.parseInt(taskIdAsString);
            return this.getTask(taskId);
        } catch (NumberFormatException e) {
            throw new CommandException("The Id is not a number.");
        }
    }

    /**
     * Gets list.
     *
     * @param name the name
     * @return the list
     */
    public TaskList getList(String name) {
        return allLists.get(name);
    }

    /**
     * Is valid date format boolean.
     *
     * @param dateStr the date str
     * @return the boolean
     */
    public boolean isValidDateFormat(String dateStr) {
        if (dateStr == null) {
            return false;
        }
        try {
            LocalDate.parse(dateStr);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    /**
     * Gets all parent task.
     *
     * @return the all parent task
     */
    public List<Task> getAllParentTask() {
        List<Task> result = new ArrayList<>();
        for (Task currenTask : allTasks.values()) {
            if (currenTask.getParent() == null) {
                result.add(currenTask);
            }
        }
        return result;
    }

    /**
     * Gets all tasks.
     *
     * @return the all tasks
     */
    public Collection<Task> getAllTasks() {
        return allTasks.values();
    }
}