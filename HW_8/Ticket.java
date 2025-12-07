package HW_8;

abstract class Ticket{
    private int id;
    String description;
    private String status = "New";

    public Ticket(String description){
        this.description = description;
    }

    abstract void setDescription(String description);

    public String getDescription(){
        return description;
    }

    public int getId(){
        return id;
    }

    public String getStatus(){
        return status;
    }

    public void takeTicket(String status){
        if (this.status.equalsIgnoreCase("New") & status.equalsIgnoreCase("In progress")){
            this.status = status;
        } else {
            throw new IllegalArgumentException();
        }
    }

    public void closeTicket(String status){
        if (this.status.equalsIgnoreCase("In progress") & status.equalsIgnoreCase("Closed")){
            this.status = status;
        } else {
            throw new IllegalArgumentException();
        }
    }

}