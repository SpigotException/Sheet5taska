
package edu.kit.kastel.logic.tasks;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * The type Task list.
 *
 * @author urqwq
 */
public class TaskList {
    private ArrayList<Task> tasksList = new ArrayList<>();
    private String name;
    private Set<String> tags = new HashSet<>();

    /**
     * Instantiates a new Task list.
     *
     * @param name the name
     */
    public TaskList(String name) {
        this.name = name;
    }

    /**
     * Add tags.
     *
     * @param tag the tag
     */
    public void addTags(String tag) {
        tags.add(tag);
    }

    /**
     * Add task.
     *
     * @param task the task
     */
    public void addTask(Task task) {
        if (!tasksList.contains(task)) {
            tasksList.add(task);
        }
    }

    /**
     * Gets name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets tasks.
     *
     * @return the tasks
     */
    public List<Task> getTasks() {
        return tasksList;
    }

    /**
     * Gets tags.
     *
     * @return the tags
     */
    public Set<String> getTags() {
        return tags;
    }

}