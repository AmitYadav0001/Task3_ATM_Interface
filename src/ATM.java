import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===*===*===*===*===*===*===*===*--WELCOME TO CSDC BANK--*===*===*===*===*===*===*===*===*--");
        BankAccount bank = new BankAccount();

        if (!bank.pinValidation()) {
            return; // or System.exit(0);
        }

        int option;
        do {
            System.out.println("\n1. Deposit");
            System.out.println("2. Check Balance");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            option = sc.nextInt();
            switch (option) {
                case 1 -> bank.deposit();
                case 2 -> bank.checkBalance();
                case 3 -> bank.withdraw();
                case 4 -> bank.exit();
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
        while (option != 4);


    }
}




