package cc.dreamcode.goxyalert.alert;

// Serializable payload carried over goxy-pubsub: the notice type name and the
// raw message text. Needs a no-arg constructor and getters/setters for the
// pubsub (de)serializer.
public class AlertMessage {

    private String type;
    private String message;

    public AlertMessage() {
    }

    public AlertMessage(String type, String message) {
        this.type = type;
        this.message = message;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
