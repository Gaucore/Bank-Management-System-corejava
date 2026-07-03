class SavingsAccount extends BankAccount {

    public SavingsAccount(int accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public void calculateInterest(){
        double interest = getBalance() *0.07;
        System.out.println("Saving Account Interest :  ₹" + interest);
    }

}