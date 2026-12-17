class Employee{
    static int employee_id=1001;
    static int total;
    String name;
    double salary;
    int id;

    Employee(String name,double salary){
        this.name=name;
        this.salary=salary;
        id=employee_id;
        total++;
        employee_id++;

    }
    static void totalemp(){
        System.out.println(total);

    }
    static void display(Employee obj){
        System.out.println(obj.id);
        System.out.println(obj.name);
        System.out.println(obj.salary);
        

    }
}
public class program3{
    public static void main(String[] args) {
        Employee emp1=new Employee("harish",100000);
                Employee emp2=new Employee("dinesh",100000);
                Employee.totalemp();
        Employee.display(emp1);
        Employee.display(emp2);


    }
}