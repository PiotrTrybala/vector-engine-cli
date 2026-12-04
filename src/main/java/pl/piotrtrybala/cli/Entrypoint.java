package pl.piotrtrybala.cli;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.piotrtrybala.cli.args.CommandArgs;

import java.io.Console;

public class Entrypoint {

    private static final Logger LOGGER = LogManager.getLogger(Entrypoint.class.getName());
    private static Entrypoint instance;

    private final CommandArgs commandArgs;
    private final Prompt prompt;

    private Entrypoint(String[] args) {
        this.commandArgs = new CommandArgs(args);
        this.prompt = new Prompt();
    }

    public static void initialize(String[] args) {
        if (instance != null) {
            throw new IllegalStateException("instance is already initialized");
        }
        LOGGER.info("initializing entrypoint");
        instance = new Entrypoint(args);
    }

    public static Entrypoint getInstance() {
        return instance;
    }

    public void run() {
        if (instance == null) {
            throw new IllegalStateException("instance is not initialized");
        }

        try {
            LOGGER.info("running entrypoint");
            prompt.run();
        } catch(Exception e) {
            throw new RuntimeException(e);
        }
    }
}
