package workflow;
@SuppressWarnings("ALL")
public class MoveCommand extends AbstractWorkflowCommand{
    private Ticket ticket;
    private Status newStatus;

    public MoveCommand(WorkflowBoard board, Ticket ticket, Status newStatus) {
        super(board);
        this.ticket=ticket;
        this.newStatus=newStatus;
    }
    @Override
    public void performCommand(){
        board.getToDoTickets().remove(ticket);
        board.getInProgress().remove(ticket);
        board.getCompleted().remove(ticket);

        switch(newStatus){
            case TO_DO: board.getToDoTickets().add(ticket);
            case IN_PROGRESS: board.getInProgress().add(ticket);
            case COMPLETED: board.getCompleted().add(ticket);
        }
        ticket.setStatus(newStatus);
        board.log("Moved Ticket: "+ticket.getTitle() + " to "+newStatus);
    }
}
