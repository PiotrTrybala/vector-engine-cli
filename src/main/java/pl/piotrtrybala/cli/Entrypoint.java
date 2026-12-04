package pl.piotrtrybala.cli;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pl.piotrtrybala.cli.args.Argument;
import pl.piotrtrybala.cli.args.CommandArgs;
import pl.piotrtrybala.sdk.ClientContext;
import pl.piotrtrybala.sdk.IClient;
import pl.piotrtrybala.sdk.impl.Client;

import java.io.Console;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.channels.SocketChannel;

public class Entrypoint {

    private static final Logger LOGGER = LogManager.getLogger(Entrypoint.class.getName());
    private static Entrypoint instance;

    private final CommandArgs commandArgs;
    private final EntrypointConfig config;
    private final Prompt prompt;
    private IClient client;

    private Entrypoint(String[] args) {
        this.commandArgs = new CommandArgs(args);
        this.prompt = new Prompt();
        this.config = new EntrypointConfig();

        EntrypointConfig.ConnectionConfig connectionConfig = this.config.getConnectionConfig();

        this.client = new Client(
                connectionConfig.port(),
                connectionConfig.host()
        );

        this.client.start();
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

            String username = "";
            if (commandArgs.getArgument("username") == null) {
                username = prompt.readLine("Enter username: ");
            } else {
                Argument arg = commandArgs.getArgument("username");
                username = arg.getString();
            }

            String password = prompt.readPassword("Enter password: ");

            System.out.println("Entered user data: " + username + " " + password);



            while (true) {
                String command = prompt.readLine("> ");
                System.out.println("ECHO: " + command);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
