package pl.piotrtrybala.cli.args;

import java.util.Objects;

public class Argument {

    private final String key;
    private final Object value;

    public Argument(String key, String value) {
        this.key = key;

        this.value = this.parseValue(value);
    }

    private Object parseValue(String value) {
        try {
            return Integer.parseInt(value);
        } catch(NumberFormatException ignored) {}

        if ("true".equalsIgnoreCase(value) || "false".equalsIgnoreCase(value)) {
            return Boolean.parseBoolean(value);
        }

        return value;
    }

    public int getInt() {
        return (int) value;
    }

    public boolean getBoolean() {
        return (boolean) value;
    }

    public String getString() {
        return value.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Argument argument = (Argument) o;
        return Objects.equals(key, argument.key) && Objects.equals(value, argument.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value);
    }
}
