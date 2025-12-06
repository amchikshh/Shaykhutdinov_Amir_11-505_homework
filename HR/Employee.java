package HR;

public class Employee extends User implements SetSalary, GetInfo {

    public Employee(String fio, String post, int oklad) {
        super(fio, post, oklad);
    }

    @Override
    public int getTotalAmount(){
        return this.oklad;
    }



}
