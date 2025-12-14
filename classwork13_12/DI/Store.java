package classwork13_12.DI;

public class Store {
    private final Transaction transaction;

    public Store(Transaction transaction){
        this.transaction = transaction;
    }

    public void toPay(int amount){
        transaction.doTransaction(amount);
    }
}
