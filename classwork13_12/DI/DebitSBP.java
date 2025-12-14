package classwork13_12.DI;

public class DebitSBP implements BankCard {
    @Override
    public void toReturnTransaction() {

    }

    @Override
    public void doTransaction(int amount) {
        System.out.println("Оплата по СБП");
    }
}
