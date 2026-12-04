package pl.piotrtrybala.cli;

public class EntrypointConfig {

    private static final int PORT = 15575;
    private static final String HOST = "localhost";

    private final ConnectionConfig connectionConfig;

    public static class ConnectionConfig {
        private final int port;
        private final String host;

        public ConnectionConfig() {
            this.port = PORT;
            this.host = HOST;
        }

        public ConnectionConfig(int port, String host) {
            this.port = port;
            this.host = host;
        }
    }

    public EntrypointConfig() {
        this.connectionConfig = new ConnectionConfig();
    }

    public ConnectionConfig getConnectionConfig() {
        return connectionConfig;
    }
}
