package raf.messages;

import java.io.Serializable;

public class InfoMessage implements Serializable {

    String txt;

    public InfoMessage(){

    }

    public InfoMessage(String txt) {
        this.txt = txt;
    }

    public String getTxt() {
        return txt;
    }


}
