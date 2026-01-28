package edu.kit.kastel.logic.tasks;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * The type Task.
 *
 * @author urqwq
 *
 */
public class Task {
    private int id;
    private String name;
    private boolean done = false;
    private Priority priority = Priority.NO;
    private LocalDate date;
    private Task parent = null;
    private List<Task> subTask = new ArrayList<>();
    private Set<String> tags = new HashSet<>();

    /**
     * Instantiates a new Task.
     *
     * @param id   the id
     * @param name the name
     */
    public Task(int id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Gets sub task.
     *
     * @return the sub task
     */
    public List<Task> getSubTask() {
        return subTask;
    }

    /**
     * Sets parent.
     *
     * @param parent the parent
     */
    public void setParent(Task parent) {
        this.parent = parent;
    }

    /**
     * Gets parent.
     *
     * @return the parent
     */
    public Task getParent() {
        return this.parent;
    }

    /**
     * Add subtask.
     *
     * @param child the child
     */
    public void addSubtask(Task child) {
        if (child.getParent() != null) {
            child.getParent().removeSubtask(child);
        }
        this.subTask.add(child);
        child.setParent(this);
    }

    /**
     * Remove subtask.
     *
     * @param task the task
     */
    public void removeSubtask(Task task) {
        this.subTask.remove(task);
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
     * Gets id.
     *
     * @return the id
     */
    public int getId() {
        return id;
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
     * Is done boolean.
     *
     * @return the boolean
     */
    public boolean isDone() {
        return done;
    }

    /**
     * Sets done.
     *
     * @param done the done
     */
    public void setDone(boolean done) {
        this.done = done;
    }

    /**
     * Gets priority.
     *
     * @return the priority
     */
    public Priority getPriority() {
        return this.priority;
    }

    /**
     * Sets priority.
     *
     * @param priority the priority
     */
    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    /**
     * Gets date.
     *
     * @return the date
     */
// NEU: Rückgabetyp LocalDate
    public LocalDate getDate() {
        return this.date;
    }

    /**
     * Sets date.
     *
     * @param date the date
     */
// NEU: Parameter LocalDate
    public void setDate(LocalDate date) {
        this.date = date;
    }

    /**
     * Gets sub tasks.
     *
     * @return the sub tasks
     */
    public List<Task> getSubTasks() {
        return subTask;
    }

    /**
     * Gets tags.
     *
     * @return the tags
     */
    public Set<String> getTags() {
        return tags;
    }

    /**
     * Return all sub tasks list.
     *
     * @return the list
     */
    public List<Task> returnAllSubTasks() {
        List<Task> result = new ArrayList<>();
        result.add(this);
        for (Task child : new ArrayList<>(subTask)) {
            result.addAll(child.returnAllSubTasks());
        }
        return result;
    }

    /**
     * Sets done recursively.
     *
     * @param done the done
     */
    public void setDoneRecursively(boolean done) {
        this.done = done;
        for (Task child : subTask) {
            child.setDoneRecursively(done);
        }
    }

    /**
     * Gets subtask count.
     *
     * @return the subtask count
     */
    public int getSubtaskCount() {
        int count = 0;
        for (Task child : subTask) {
            count += 1 + child.getSubtaskCount();
        }
        return count;
    }
}