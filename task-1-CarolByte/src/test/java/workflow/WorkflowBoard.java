package workflow;
import javax.naming.Name;
import java.util.ArrayList;
import java.util.List;
@SuppressWarnings("ALL")
public class WorkflowBoard {
    private List<Ticket> toDo=new ArrayList<Ticket>();
    private List<Ticket> inProgress=new ArrayList<Ticket>();
    private List<Ticket> completed=new ArrayList<Ticket>();
    private List<String>auditLog=new ArrayList<>();

    public List<Ticket> getToDoTickets() {
        return toDo;
    }
    public List<Ticket> getInProgress() {
        return inProgress;
    }
    public List<Ticket> getCompleted() {
        return completed;
    }
    public List<String> getAuditLog() {
        return auditLog;
    }
    public void log(String entry){
        auditLog.add(entry);
    }


}
