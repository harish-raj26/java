class A{
    void display(){
        System.out.println("base");

    }

}
class B extends  A{
    void display(){
        System.out.println("derived");
    }
}
public class poly1{
    public static void main(String[] args){
        A obj=new A();
        obj.display();
        
        }
}