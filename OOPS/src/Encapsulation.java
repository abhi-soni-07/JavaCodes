public class Encapsulation {
    public static void main(String[] args) {
        AccountDetails ac=new AccountDetails();
        ac.deposit(5000);
        ac.deposit(200);
        ac.withdraw(500);
        ac.withdraw(5000);
        ac.getBalance();
    }
}
class AccountDetails {
    private String accountHolder;
    private double balance;

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if(amount>0){
            balance+=amount;
            System.out.println("deposited amount is "+amount+" and total balance is "+balance);
        }else{
            System.out.println("Ibnvalid");
        }
    }
    public void withdraw(double amount){
        if(amount<=balance){
            balance-=amount;
            System.out.println("withdrawl amount is "+amount+" and total balance is "+balance);
        }else{
            System.out.println("Insufficient balance");
        }
    }
}