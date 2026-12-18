class Electricity{
    static double price=5.5;
    int consumption;
    int customer_no;

    Electricity(int customer_no,int consumption) {
        this.customer_no=customer_no;
        this.consumption=consumption;

    }
static void calculate(Electricity obj){
    System.out.println(obj.consumption*price);
}
static void changeinterest(double inc){
    price=price+inc;


}
    
}
public class program6{
    public static void main(String[] args) {
        Electricity  ec=new Electricity(1,400);
       Electricity.calculate(ec);
       Electricity.changeinterest(6);
       Electricity ec2=new Electricity(2,400);
       Electricity.calculate(ec2);
    }
}