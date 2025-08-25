import java.util.Scanner;

public class BankAccount {


    private int amount;
    private int balance;
    private final int correctPin=1234; // taki koi change na kr ske
    Scanner sc = new Scanner(System.in);


    public boolean pinValidation() {

        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter ATM PIN: ");
            try {
                int pin = sc.nextInt();

                if (pin == correctPin) {
                    System.out.println("PIN Verified.");
                    // then ek method hoga wo call ho jayega jb bnayenge tb
                    return true;
                } else {
                    System.out.println("Incorrect Pin! Try Again");
                }
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter numbers only.");
                sc.next();
                i--;
                continue;
            } // after 3 failed attempts
            if (i == 3) {
                System.out.println("Too many failed attempts. Exiting...");
                return false;
            }
        }
        return true;
    }

    public int checkBalance() {
        System.out.println("Your Account Balance : " + balance);
        return balance;
    }

    public int deposit() {
        System.out.print("Enter Your Amount : ");
        amount = sc.nextInt();
        if (amount <= 0) {
            System.out.println("Invalid amount. Please enter a positive number.");
            return balance;
        }
        System.out.println("Amount Deposited Successfully!!..");
        balance = balance + amount;
        return balance;

    }

    public int withdraw() {
        System.out.print("Enter the amount to withdraw :");
        int withdraw = sc.nextInt();
        if (withdraw <= 0) {
            System.out.println("Invalid amount. Please enter a positive number.");
            return balance;
        }
        if (withdraw <= balance) {
            balance -= withdraw;
            System.out.println("Withdrawal Successful.");
        } else {
            System.out.println("Insufficient Balance!");
        }

        return balance;
    }

    public void exit() {
        System.out.println("ThankYou!! Have a Nice Day");
        return;
    }

}
