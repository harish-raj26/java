class octal {
    void dec_oct(int n){
        int rem=0;
        String res="";
        while(n>1){
            rem=n%8;
            char oc=(char)(rem+'0');
            res=res+oc;

            n=n/8;

        }if(n==1){
            res=res+'1';
        }else{
            res=res+'0';
        }
System.out.println(new StringBuilder(res).reverse());
    }
}
public class decimal_octal{
    public static void main(String[]args){
        octal d=new octal();
        d.dec_oct(10);

    }
}