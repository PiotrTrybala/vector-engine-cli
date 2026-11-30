package pl.piotrtrybala.cli;

import pl.piotrtrybala.cli.client.Client;
import pl.piotrtrybala.cli.client.ClientImpl;

import java.io.Console;

public class Prompt {

    private final Console console;
    private final Client client;

    public Prompt() {
        this.console = System.console();
        this.client = new ClientImpl();
    }

    public void run() {

        while(true) {

            String username = console.readLine("Enter username: ");
            String password = new String(console.readPassword("Enter password: "));

        }

    }

}
