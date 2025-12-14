package classwork13_12;
import classwork13_12.SR.Order;
import classwork13_12.SR.Printer;
import classwork13_12.SR.Saver;
import classwork13_12.OC.emailNot;
import classwork13_12.OC.smsNot;
import classwork13_12.OC.telegramNot;
import classwork13_12.OC.NotService;

public class Main {
    public static void main(String[] args){
        Order order = new Order("JH", 1);
        Printer printer = new Printer();
        printer.print(order.getProduct());
        Saver saver = new Saver();
        saver.saveDataBase(order);

        NotService notService1 = new telegramNot();
        NotService notService2 = new smsNot();
    }
}
