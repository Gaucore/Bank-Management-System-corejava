import java.util.Scanner;

class BankService{
    Scanner sc = new Scanner(System.in);
    BankAccount[] accounts = new BankAccount[10];
    int count = 0;

    public void createAccount(){
        if(count == accounts.length){
            System.out.println("Bank Storage Full");
            return;
        }

        System.out.println("Enter Account Number :-");
        int accountNumber  = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Customer Name :-");
        String customerName = sc.nextLine();

        System.out.println("Enter the balance :-");
        double balance = sc.nextDouble();

        System.out.println(" --------- Select Account Type -------- ");
        System.out.println("1.Savings Account");
        System.out.println("2.Current Account");
        System.out.println("Choice :-");

        int choice = sc.nextInt();

        if(choice == 1){
            accounts[count] =new SavingsAccount(accountNumber, customerName, balance) ;
        }
        else if(choice == 2){
            accounts[count] = new CurrentAccount(accountNumber, customerName, balance);
        }
        else{
            System.out.println("Invalid Account TYpe.");
            return;
        }
        count++;
        System.out.println("Account Created Successfully");
    }

    public void viewAccounts(){
        if(count == 0){
            System.out.println("No Accounts Found.");
            return;
        }
        for(int i=0;i<count;i++){
            accounts[i].displayAmount();
        }
    }


    public BankAccount searchAccount(int accountNumber){
        for(int i = 0; i<count ; i++){
            if(accounts[i].getAccountNumber() == accountNumber){
                return accounts[i];
            }
        }
        return null;
    }

    public void depositMoney(){
        System.out.println("Enter Account Number :-");
        int accountNumber = sc.nextInt();
        BankAccount account =  searchAccount(accountNumber);
        if(account == null){
            System.out.println("Account not found");
            return;
        }

        System.out.println("Enter Amount :-");
        double amount =sc.nextDouble();
        System.out.println("\nSelect Payment Method");
        System.out.println("1. UPI");
        System.out.println("2. Card");
        System.out.print("Choice : ");

        int choice = sc.nextInt();

        Payment payment;

        if (choice == 1) {

            payment = new UPIPayment();

        } else if (choice == 2) {

            payment = new CardPayment();

        } else {

            System.out.println("Invalid Payment Method.");
            return;

        }

        payment.pay(amount);

        account.deposite(amount);
    }

    public void withdrawMoney(){
        System.out.println("Enter Account Number :-");
        int accountNumber = sc.nextInt();
        BankAccount account =  searchAccount(accountNumber);
        if(account == null){
            System.out.println("Account not found");
            return;
        }

        System.out.println("Enter Amount :-");
        double amount =sc.nextDouble();
        account.withdraw(amount);
    }   

    public void calculateInterest(){
        System.out.println("Enter Account Number :-");
        int accountNumber = sc.nextInt();
        BankAccount account = searchAccount(accountNumber);
        if(account == null){
            System.out.println("Account Not found");
            return;
        }
        account.calculateInterest();
    }
}