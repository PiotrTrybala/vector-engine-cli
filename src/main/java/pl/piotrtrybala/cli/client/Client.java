package pl.piotrtrybala.cli.client;

public interface Client {
    void auth(String username, String password);
    void show();
}
