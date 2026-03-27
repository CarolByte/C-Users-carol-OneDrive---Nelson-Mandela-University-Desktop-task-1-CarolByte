package workflow;
@SuppressWarnings("ALL")
public class AlterCommand extends AbstractWorkflowCommand{
    private Ticket ticket;
    private String newTitle;

    public AlterCommand(WorkflowBoard board, Ticket ticket, String newTitle) {
        super(board);
        this.ticket = ticket;
        this.newTitle = newTitle;
    }
    @Override
    public void performCommand(){
        ticket.setTitle(newTitle);
        board.log("Altered Ticket: "+ticket.getId() + " title to " + newTitle);
    }
}
