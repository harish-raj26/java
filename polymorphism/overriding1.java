class Employee{
    int id;
    int name;
    int b=70000;
    int d;
    int days;
    Employee(){
        this.d=10000;
    this.days=30;
    }
     Employee(int d, int days) {
        this.d = d;
        this.days = days;
    }
       protected void calculateSalary(){
        System.out.println("Calculating Salary of Employee");
    }
}
class permanentEmployee extends Employee{
    protected void calculateSalary(){
        System.out.println(b+(b*0.20)+(b*0.10));
    }
}
class contractEmployee extends Employee{
    contractEmployee(int d, int days) {
    super(d, days);
}
    protected void calculateSalary(){
       
        System.out.println(d*days);
    }
}
class internEmployee extends Employee{
    protected void calculateSalary(){
        System.out.println(12000);
    }
}
public class overriding1{
    public static void main(String args[]){
        permanentEmployee p=new permanentEmployee();
        p.calculateSalary();
        contractEmployee c=new contractEmployee(10000,30);
        c.calculateSalary();
        internEmployee i=new internEmployee();
        i.calculateSalary();
    }
}