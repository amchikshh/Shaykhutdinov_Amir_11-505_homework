package HW_8;

public class VIPTicket extends SupportTicket{

    public VIPTicket(String description){
        super(description);
        this.description = description + " СРОЧНО";
    }

    public void escalate(){
        changePriority(5);
    }

    @Override
    public void setDescription(String description){
        this.description = description + " СРОЧНО";
    }
}