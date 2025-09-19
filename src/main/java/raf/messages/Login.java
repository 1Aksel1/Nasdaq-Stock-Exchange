package raf.messages;

import java.io.Serializable;

public class Login implements Serializable {

    String username;

    public Login(){

    }

    public Login(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }


}
