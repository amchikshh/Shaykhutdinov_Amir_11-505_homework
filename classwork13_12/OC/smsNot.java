package classwork13_12.OC;

public class smsNot implements NotService {
    @Override
    public void send(){
        System.out.println("отправлено по смс");
    }
}
