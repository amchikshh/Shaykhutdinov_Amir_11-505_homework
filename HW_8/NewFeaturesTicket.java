package HW_8;

public class NewFeaturesTicket extends Ticket{
    private String feature;

    public NewFeaturesTicket(String description){
        super(description);
    }

    @Override
    public void setDescription(String description){
        this.description = description;
    }

    public String getFeature(){
        return feature;
    }

    public void setFeature(String feature) {
        this.feature = feature;
    }
}