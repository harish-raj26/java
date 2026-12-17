class Account{
    int acc_no;
    double balance;
    static int interest=6;
    Account(int acc_no,double balance){
        this.acc_no=acc_no;
        this.balance=balance;

    }
    static void calc_interest(Account obj1){
        System.out.println(obj1.balance*interest/100);
    }
    static void inc_interest(int i){
        interest+=i;
    }
    }
    public class program2{
        public static void main(String[] args) {
            System.out.println("before interest increase");
            Account obj1=new Account(1,100000);
            Account.calc_interest(obj1);
            Account obj2=new Account(2,200000);
            Account.calc_interest(obj2);
            System.out.println("after interest increase");
            Account.inc_interest(3);
            Account.calc_interest(obj1);
            Account.calc_interest(obj2);


        }
    }