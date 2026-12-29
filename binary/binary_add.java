class binary{
    void bin_add(String a,String b){
        int i=a.length()-1;
        int j=b.length()-1;
        int c=0;
        int b1,b2,sum;
        String res="";
        while(i>=0||j>=0||c!=0){
            b1=i>=0?a.charAt(i)-'0':0;
            b2=j>=0?b.charAt(j)-'0':0;
            sum =b1+b2+c;
            c=sum/2;
            sum=sum%2;
            res=res+sum;
            i--;
            j--;        
                    
                }
        System.out.println(new StringBuilder(res).reverse());
    }
}


public class binary_add{
    public static void main(String[]args){
        binary b=new binary();
        b.bin_add("1100","1010");

    }
}