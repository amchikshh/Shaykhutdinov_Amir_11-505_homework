package HR;

public class Manager extends Employee implements SetSalary, GetInfo {
    private int bonus;

    public Manager(String fio, String post, int oklad, int bonus) {
        super(fio, post, oklad);
        this.bonus = bonus;
    }

    @Override
    public int getTotalAmount(){
        return this.oklad + this.bonus;
    }

}
