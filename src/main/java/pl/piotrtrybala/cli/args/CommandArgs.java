package pl.piotrtrybala.cli.args;

import java.util.HashMap;

public class CommandArgs {

    private final HashMap<String, Argument> arguments;

    public CommandArgs(String[] args) {
        this.arguments = new HashMap<>();
        this.parse(args);
    }

    private void parse(String[] args) {
        for (int i = 1; i < args.length - 1; i++) {
            String key = args[i].toLowerCase().trim();

            if (key.startsWith("--")) {
                key = key.substring(0, 2);
            }

            String value = args[i + 1].trim();
            this.arguments.put(key, new Argument(key, value));
        }
    }

    public Argument getArgument(String key) {
        return arguments.get(key);
    }
}
