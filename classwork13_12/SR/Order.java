package classwork13_12.SR;

public class Order {
    private String product;
    private int amount;

    public Order(String product, int amount) {
        this.product = product;
        this.amount = amount;
    }

    public String getProduct(){
        return product;
    }
}
