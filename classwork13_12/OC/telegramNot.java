package classwork13_12.OC;

public class telegramNot implements NotService {
    @Override
    public void send(){
        System.out.println("отправлено в тг");
    }
}
