package raf.messages;

import java.io.Serializable;

public class LoginResponse implements Serializable {

    private String username;
    private boolean loggedIn;

    public LoginResponse() {
    }

    public LoginResponse(String username, boolean loggedIn) {
        this.username = username;
        this.loggedIn = loggedIn;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    public void setLoggedIn(boolean loggedIn) {
        this.loggedIn = loggedIn;
    }


}
