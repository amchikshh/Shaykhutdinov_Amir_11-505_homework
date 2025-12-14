package classwork13_12.OC;

public class Notification {
    public void SendNot(String type){
        if (type.equals("email")){
            System.out.println("письмо на почте");
        } else if (type.equals("смс")){
            System.out.println("письмо по смс");
        }
    }
}
