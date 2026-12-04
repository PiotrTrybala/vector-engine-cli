package pl.piotrtrybala.cli;

import pl.piotrtrybala.cli.client.Client;
import pl.piotrtrybala.cli.client.ClientImpl;

import java.io.Console;
import java.util.Scanner;

public class Prompt {

    private final Console console;
    private final Scanner scanner;
    private final Client client;

    public Prompt() {
        this.console = System.console();
        this.scanner = new Scanner(System.in);
        this.client = new ClientImpl();
    }

    public String readLine(String prompt) {
        if (this.console != null) {



        } else {

        }

    }

    public String readPassword(String prompt) {
        if (this.console != null) {

        } else {

        }
    }

    public void run() {
        while(true) {
            String username = console.readLine("Enter username: ");
            String password = new String(console.readPassword("Enter password: "));

            System.out.println("Entered: " + username + " " + password);

        }

    }

}
