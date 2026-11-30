package pl.piotrtrybala.cli.client;

public class Context {

    private volatile boolean authenticated;

    public Context() {
        this.authenticated = true;
    }

    public boolean isAuthenticated() {
        return authenticated;
    }

    public void setAuthenticated(boolean authenticated) {
        this.authenticated = authenticated;
    }
}
