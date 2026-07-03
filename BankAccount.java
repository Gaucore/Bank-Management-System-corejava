abstract class BankAccount{
    private int accountNumber;
    private String customerName;
    private double balance;

     public BankAccount(int accountNumber, String customerName, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
    }

    public int getAccountNumber(){
        return accountNumber;
    }

    public String getCustomerName(){
        return customerName;
    }

    public double getBalance(){
        return balance;
    }

    public void setAccountNumber(int accountNumber){
        this.accountNumber=accountNumber;
    }

    public void setCustomerName(String customerName){
        this.customerName = customerName;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    public void deposite(double amount){
        balance +=amount;
        System.out.println("₹" + amount + " deposited successfully.");
    }

    public void withdraw(double amount){
        if(amount > balance){
            System.out.println("Insufficient Amount");
        }
        else{
            balance -=amount;
            System.out.println("₹" + amount + "Withdraw successfully");
        }
    }

    public void displayAmount(){
        System.out.println("===============================================");
        System.out.println("Account Number : -" + accountNumber);
        System.out.println("Customer Name : -" + customerName);
        System.out.println("Balance : - ₹" + balance);

    }

    public abstract void calculateInterest();
    
}