


class Software{
    static String app_name;
    static String version;
    static int max;
    
    static {
        app_name="google";
        version="2.o";
        max=100;

        
    }
    static void display(){
        System.out.println(app_name);
        System.out.println(version);
        System.out.println(max);

    }
    static void check(String app_name,String version,int max){
        if(Software.app_name.equals(app_name) &&Software.version.equals(version)&&Software.max>=max){
            System.out.println("valid");
            System.out.println(Software.app_name + " " + Software.version + " " + Software.max);

        }else{
            System.out.println(Software.app_name + " " + Software.version + " " + Software.max);
            System.err.println("invalid");
        }

    }
}
public class program4{
    public static void main(String[] args) {
        
        Software.check("google","2.o",100);
    }
}