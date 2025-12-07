package HW_8;

public interface Review {
    void giveRating(int rating);
    void leaveComment(String comment);
    int getRating();
    String getComment();
}