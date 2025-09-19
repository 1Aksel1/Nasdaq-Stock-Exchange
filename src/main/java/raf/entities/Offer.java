package raf.entities;

public class Offer {

    private boolean successful;
    private String message;
    private String type;

    public Offer(boolean successful, String message) {
        this.successful = successful;
        this.message = message;
    }

    public Offer(boolean successful, String message, String type) {
        this.successful = successful;
        this.message = message;
        this.type = type;
    }

    public boolean isSuccessful() {
        return successful;
    }

    public void setSuccessful(boolean successful) {
        this.successful = successful;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "Offer{" +
                "successful=" + successful +
                ", message='" + message + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
