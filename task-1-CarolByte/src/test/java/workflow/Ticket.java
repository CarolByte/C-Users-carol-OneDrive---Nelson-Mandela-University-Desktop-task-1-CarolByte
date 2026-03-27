package workflow;

public class Ticket {
    private static int counter =1;
    private final String id;
    private String title;
    private String description;
    private String priority;
    private Status status;

    public Ticket(String title){
        this.id="T" + counter++;
        this.title=title;
        this.status=Status.TO_DO;
    }

    public static int getCounter() {
        return counter;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getPriority() {
        return priority;
    }

    public Status getStatus() {
        return status;
    }

    public static void setCounter(int counter) {
        Ticket.counter = counter;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
