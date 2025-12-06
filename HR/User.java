package HR;

abstract class User {
    protected String fio;
    protected String post;
    protected int oklad;

    public User(String fio, String post, int oklad) {
        this.fio = fio;
        this.post = post;
        this.oklad = oklad;
    }

    public  String getFio(){
        return fio;
    }

    public String getPost(){
        return post;
    }

    public int getOklad(){
        return oklad;
    }

    public void setPost(String post){
        this.post = post;
    }

    public abstract int getTotalAmount();

    public void setOklad(int percent){
        if (this.oklad <= 0){
            System.out.println("Оклад не может быть меньше или равен нулю");
        } else {
            this.oklad = this.oklad * (percent/100 + 1);
        }
    }
}
