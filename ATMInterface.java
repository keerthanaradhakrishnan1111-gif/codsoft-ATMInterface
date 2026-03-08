 import java.util.Scanner;
 class BankAccount {
    double balance = 1000;
    void deposite(double amount){
        balance += amount;
        System.out.println("Deposit Successful");
    }
    void withdraw(double amount){
        if(amount<= balance){
            balance -= amount;
            System.out.println("Withdrawal Successful");

        }
        else{
            System.out.println("Insufficient balance");
        }
    }
    void balancecheck(){
        System.out.println("Balance: Rupees"+balance);
    } 
 }


public class ATMInterface {
    public static void main (String[]args)
    {
        Scanner scan = new Scanner(System.in);
        BankAccount account = new BankAccount();
        int choice;
        do{
            System.out.println("\n1.Check Balance\n2.Deposite\n3.Withdraw\n4.Exit");
            System.out.println("Enter choice: ");
            choice = scan.nextInt();
            switch(choice)
            {
                case 1:
                    account.balancecheck();
                    break;
                case 2:
                    System.out.println("Enter deposite amount");
                    account.deposite(scan.nextDouble());
                    break;
                case 3:
                    System.out.println("enter Withdraw amount");
                    account.withdraw(scan.nextDouble());   
                    break;
                case 4:
                    System.out.println("Thank You"); 
                    break;
                default:
                    System.out.println("Invalid choice");            
            }
        } while (choice != 4 );
    }
}
    

