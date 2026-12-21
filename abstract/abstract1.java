abstract class Employees {
    int id;
    String name;

    Employees(int id, String name) {
     this.id = id;
     this.name = name;
    }
    abstract void calc_salaray();
    void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}
class teaching_staff extends Employees {
    int salary;
    teaching_staff(int id, String name, int salary) {
        super(id, name);
        this.salary = salary;
    }
    void calc_salaray() {
        System.out.println("Salary of teaching staff: " + salary);
    }
}
class non_teaching_staff extends Employees {
    int salary;
    non_teaching_staff(int id, String name, int salary) {
        super(id, name);
        this.salary = salary;
    }
    void calc_salaray() {
        System.out.println("Salary of non-teaching staff: " + salary);
    }
}
public class abstract1 {
    public static void main(String[] args) {
        teaching_staff t1 = new teaching_staff(1, "John", 50000);       
        non_teaching_staff nt1 = new non_teaching_staff(2, "Jane", 40000);
        t1.calc_salaray();
        nt1.calc_salaray();
        t1.display();
        nt1.display();  
    }
}       