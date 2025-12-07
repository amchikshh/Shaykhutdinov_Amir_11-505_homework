package HW_8;

public class SupportTicket extends Ticket implements Prioritize, Review {
    private int priority;
    private int rating;
    private String comment;

    public SupportTicket(String description) {
        super(description);
    }


    @Override
    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public int getPriority() {
        return priority;
    }

    @Override
    public void changePriority(int priority) {
        if (priority < 1 || priority > 5) {
            throw new IllegalArgumentException();
        } else {
            this.priority = priority;
        }
    }

    @Override
    public void giveRating(int rating) {
        if (rating > 0 & rating < 6) {
            this.rating = rating;
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override
    public void leaveComment(String comment) {
        this.comment = comment;
    }

    @Override
    public int getRating() {
        return rating;
    }

    @Override
    public String getComment() {
        return comment;
    }
}