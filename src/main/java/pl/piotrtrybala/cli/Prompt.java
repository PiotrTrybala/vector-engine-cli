package pl.piotrtrybala.cli;

import pl.piotrtrybala.sdk.IClient;

import java.io.Console;
import java.util.Scanner;

public class Prompt {

    private final Console console;
    private final Scanner scanner;

    public Prompt() {
        this.console = System.console();
        this.scanner = new Scanner(System.in);
    }

    public String readLine(String prompt) {
        if (this.console != null) {
            return console.readLine(prompt);
        } else {
            System.out.print(prompt);
            return scanner.nextLine();
        }
    }

    public String readPassword(String prompt) {
        if (this.console != null) {
            char[] password = console.readPassword(prompt);
            return new String(password);
        } else {
            System.out.print(prompt);
            return scanner.nextLine();
        }
    }
}
