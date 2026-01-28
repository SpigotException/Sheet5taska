package edu.kit.kastel;

import edu.kit.kastel.logic.commands.CommandException;
import edu.kit.kastel.logic.tasks.Task;
import edu.kit.kastel.logic.tasks.TaskList;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;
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

    public void addTask(Task task, int id) {
        allTasks.put(id, task);
    }

    public Task getTaskFromBin(int id) {
        return recycleBin.get(id);
    }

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

    public void deleteTask(int id, Task task) {
        Task parent = task.getParent();
        if (parent != null) {
            if (allTasks.containsKey(parent.getId())) {
                parent.removeSubtask(task);
            }
        }
        recycleBin.put(id, task);
        allTasks.remove(id);
    }

    public int getMaxIdOfTasks() {
        if (allTasks.isEmpty()) {
            return 0;
        }
        return Collections.max(allTasks.keySet());
    }

    public void addList(TaskList taskList, String name) {
        allLists.put(name, taskList);
    }

    public Task getTask(int id) {
        return allTasks.get(id);
    }

    public Task getTaskByString(String taskIdAsString) throws CommandException {
        try {
            int taskId = Integer.parseInt(taskIdAsString);
            return this.getTask(taskId);
        } catch (NumberFormatException e) {
            throw new CommandException("The Id is not a number.");
        }
    }

    public TaskList getList(String name) {
        return allLists.get(name);
    }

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

    public List<Task> getAllParentTask() {
        List<Task> result = new ArrayList<>();
        for (Task currenTask : allTasks.values()) {
            if (currenTask.getParent() == null) {
                result.add(currenTask);
            }
        }
        return result;
    }

    public java.util.Collection<Task> getAllTasks() {
        return allTasks.values();
    }
}