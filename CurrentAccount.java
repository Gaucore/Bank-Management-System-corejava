class CurrentAccount extends BankAccount {

    public CurrentAccount(int accountNumber , String customerName , double balance) {
        super(accountNumber,customerName,balance);
    }

    @Override
    public void calculateInterest(){
        System.out.println("Current Account does not provide interest.");

    }
    
}