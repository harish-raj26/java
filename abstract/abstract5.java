abstract class patient{
    abstract void calc_fees();
    int ID;
    String name;

}
class inpatient extends patient{
    int days;
    double rate;
    inpatient(int ID,String name,int days,double rate){
        this.ID=ID;
        this.name=name;
        this.days=days;
        this.rate=rate;
    }
    void calc_fees(){
        System.out.println("Inpatient fees: "+(days*rate));
    }
}
class outpatient extends patient{
    int visits;
    double rate;        
    outpatient(int ID,String name,int visits,double rate){
        this.ID=ID;
        this.name=name;
        this.visits=visits;
        this.rate=rate;
    }
    void calc_fees(){
        System.out.println("Outpatient fees: "+(visits*rate));
    }
}
public class abstract5 {
    public static void main(String[] args) {
        patient p1=new inpatient(101,"John",5,2000);
        patient p2=new outpatient(102,"Alice",3,500);
        p1.calc_fees();
        p2.calc_fees();
    }
}