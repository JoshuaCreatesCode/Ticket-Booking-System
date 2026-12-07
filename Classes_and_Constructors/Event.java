package Classes_and_Constructors;

public class Event {

    // These event details do not change after the event is created.
    private final String name;
    private final String date;
    private final String time;

    // Save the event details when an Event is created.
    public Event(String name, String date, String time) {
        this.name = name;
        this.date = date;
        this.time = time;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }
}
