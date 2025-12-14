package classwork13_12.ISP;

public class RobotWorker implements Worker{
    @Override
    public void work(){

    }

    @Override
    public void eat(){
        throw new IllegalArgumentException("jdsik");
    }

    @Override
    public void clear(){

    }
}
