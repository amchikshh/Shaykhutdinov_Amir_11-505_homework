package HW_8;

public class Main {
    public static void main(String[] args){
        Ticket ticket1 = new SupportTicket("1 обращение");
        Ticket ticket2 = new VIPTicket("2 обращение");
        Ticket ticket3 = new NewFeaturesTicket("3 обращение");
        Ticket ticket4 = new BugsTicket("4 обращение");

        System.out.println(ticket1.getDescription());
        System.out.println(ticket2.getDescription());
        System.out.println(ticket3.getDescription());
        System.out.println(ticket4.getDescription());

        // пример полиморфизма, все методы работают(вроде)

    }
}
