package classwork13_12.OC;

public class emailNot implements NotService{
    @Override
    public void send(){
        System.out.println("отправлено по почте");
    }
}
