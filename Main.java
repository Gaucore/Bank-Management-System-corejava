
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();
        int choice;
        do { 
            System.out.println("\n ==============================================");
            System.out.println("     Bank Management System     ");
            System.out.println("==============================================");
            System.out.println("1.Create Account");
            System.out.println("2.View All Accounts");
            System.out.println("3.Deposit Money");
            System.out.println("4.Withdraw Money");
            System.out.println("5.Calculate Interest");
            System.out.println("6.Exit");
            System.out.println("Enter your choice :-");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    service.createAccount();
                    break;
                
                case 2:
                    service.viewAccounts();
                    break;
                
                case 3:
                    service.depositMoney();
                    break;

                case 4:
                    service.withdrawMoney();
                    break;

                case 5:
                    service.calculateInterest();
                    break;

                case 6:
                    System.out.println("Thank You for Using Bank Management System.... ");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }


        } while (choice != 6);
    }
}