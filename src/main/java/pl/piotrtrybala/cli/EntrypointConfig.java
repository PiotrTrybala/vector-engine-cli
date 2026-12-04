package pl.piotrtrybala.cli;

public class EntrypointConfig {

    private static final int PORT = 15575;
    private static final String HOST = "localhost";

    private final ConnectionConfig connectionConfig;

    public record ConnectionConfig(int port, String host) {
        public ConnectionConfig() {
            this(PORT, HOST);
        }
    }

    public EntrypointConfig() {
        this.connectionConfig = new ConnectionConfig();
    }

    public ConnectionConfig getConnectionConfig() {
        return connectionConfig;
    }
}
