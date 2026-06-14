//Parent Class
class Account {
    
    private int accountNumber;
    private String holderName;
    private int balance;
    
    //Constructor
    Account(int accountNumber, String holderName, int balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
    
    //Getter Method
    public int getBalance() {
        return balance;
    }
    
    //Setter Method
    public void setBalance(int balance) {
        this.balance = balance;
    }
    
    //Deposit Amount
    public void deposit(int amount) {
        if(amount <= 0) {
            System.out.println("Invalid amount");
        } else {
            balance = amount + balance;
            System.out.println("Sucessfully deposited");
            System.out.println("Current Balance: " + balance);
        }
    }
    
    //Check Balance
    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
    
    //Method to be overridden
    public void withdraw(int amount) {
        System.out.println("Withdraw method not implemented");
    }
}

//Savings Account
class SavingsAccount extends Account {
    SavingsAccount(int accountNumber, String holderName, int balance) {
        super(accountNumber, holderName, balance);
    }
    
    @Override
    public void withdraw(int amount) {
        int currentBalance = getBalance();
        if((currentBalance - amount) >= 1000) {
            setBalance(currentBalance - amount);
            System.out.println("Withdrawal Successful");
            System.out.println("Current Balance: " + getBalance());
        } else {
            System.out.println("Minimum balance of 1000 must be maintained");
        }
    }
}

//Current Account
class CurrentAccount extends Account {
    CurrentAccount(int accountNumber, String holderName, int balance) {
        super(accountNumber, holderName, balance);
    }
    
    @Override
    public void withdraw(int amount) {
        int currentBalance = getBalance();
        if(currentBalance >= amount) {
            setBalance(currentBalance - amount);
            System.out.println("Withdrawal Successful");
            System.out.println("Current Balance: " + getBalance());
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}

//Driver Class
public class BankingSystem {
    public static void main(String[] args) {
        
        System.out.println("===== ACCOUNT =====");
        
        Account account = new Account(101, "Ramya", 5000);
        account.checkBalance();
        System.out.println();
        
        account.deposit(2000);
        System.out.println();
        
        System.out.println("===== SAVINGS ACCOUNT =====");
        
        Account savings = new SavingsAccount(101, "Ahalyaa", 5000);
        savings.withdraw(3000);
        System.out.println();
        
        System.out.println("===== CURRENT ACCOUNT =====");
        
        Account current = new CurrentAccount(101, "Hayahhh", 5000);
        current.withdraw(5000);
    }
} 