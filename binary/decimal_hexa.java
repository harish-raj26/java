class decimal {
    void dec_hex(int n){
        int rem=0;
        String res="";
        while(n>1){
            rem=n%16;
            if(rem<10){
            char bi=(char)(rem+ '0');
            res=res+bi;}
            else{
                char bi=(char)('A'+rem-10);
                res=res+bi;
            }

            n=n/16;

        }if(n==1){
            res=res+'1';
        }
System.out.println(new StringBuilder(res).reverse());
    }
}
public class decimal_hexa{
    public static void main(String[]args){
        decimal d=new decimal();
        d.dec_hex(100);

    }
}