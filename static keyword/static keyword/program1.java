class Student{
    static int  count;
    String name;
    int id;
    Student(int id,String name){
        this.name=name;
        this.id=id;
        count++;


    }
    static void display(){
        System.out.println(count);
    }

}
public class program1{
    public static void main(String[] args) {
        Student s1=new Student(1,"harish");
        Student s2=new Student(2,"dinesh");
        Student s3=new Student(3,"ajay");
        Student s4=new Student(4,"boojith");
        Student.display();

    }
}