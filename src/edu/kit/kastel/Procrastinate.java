package edu.kit.kastel;

import edu.kit.kastel.io.CommandHandler;

/**
 * The type Procrastinate.
 *
 * @author urqwq
 */
public final class Procrastinate {
    private Procrastinate() {

    }

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        TaskManager taskManager = new TaskManager();
        CommandHandler commandHandler = new CommandHandler(taskManager);
        commandHandler.handleInput();
    }
}
