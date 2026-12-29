class decimal {
    void dec_binary(int n){
        int rem=0;
        String res="";
        while(n>1){
            rem=n%2;
            char bi=(char)(rem+'0');
            res=res+bi;

            n=n/2;

        }if(n==1){
            res=res+'1';
        }else{
            res=res+'0';
        }
System.out.println(new StringBuilder(res).reverse());
    }
}
public class decimal_binary{
    public static void main(String[]args){
        decimal d=new decimal();
        d.dec_binary(10);

    }
}