class BankAccount{
    private int account_number;
    private String account_holder;
    private float balance;

    public BankAccount(int account_number , String account_holder, float balance) {
        this.account_number = account_number;
        this.account_holder = account_holder;
        this.balance = balance;
    }
    
    public int getAccountNumber(){
        return this.account_number;
    }
    public String getAccountHolder(){
        return this.account_holder;
    }
    public float getBalance(){
        return this.balance;
    }
    public void deposit(float amount){
        this.balance+=  amount;
         
    }
    public void withdraw(float amount){
        this.balance-=amount;
    }
}
public class Problem_02 {
    public static void main(String[] args) {
        BankAccount Acc = new BankAccount(437592,"Maram Taha",1002500);
        System.out.println("Your Account Balance : "+ Acc.getBalance());
        Acc.deposit(15000);
        System.out.println("Your Account Balance After Deposit : "+ Acc.getBalance());
        Acc.withdraw(10000);
        System.out.println("Your Account Balance After Withdraw : "+ Acc.getBalance());
    }
}
