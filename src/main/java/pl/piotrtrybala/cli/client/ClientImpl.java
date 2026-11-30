package pl.piotrtrybala.cli.client;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ClientImpl implements Client {

    private static final Logger LOGGER = LogManager.getLogger(ClientImpl.class.getName());

    @Override
    public void auth(String username, String password) {
        if (username == "abc" && password == "abc123") {

        }
    }

    @Override
    public void show() {

    }

}
