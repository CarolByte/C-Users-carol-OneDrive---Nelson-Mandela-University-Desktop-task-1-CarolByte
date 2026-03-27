package workflow;
@SuppressWarnings("ALL")
public class CreateCommand extends AbstractWorkflowCommand{
    private String title;

    public CreateCommand(WorkflowBoard board, String title) {
        super(board);
        this.title = title;
    }
    @Override
    public void performCommand() {
        Ticket t=new Ticket(title);
        board.getToDoTickets().add(t);
        board.log("Created Ticket: "+t.getTitle());
    }
}
