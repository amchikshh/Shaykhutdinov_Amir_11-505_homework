package classwork13_12.DI;

public class DebitCard implements BankCard {
    @Override
    public void toReturnTransaction() {

    }

    @Override
    public void doTransaction(int amount) {
        System.out.println("Оплата картой");
    }
}
