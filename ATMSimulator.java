import java.util.Scanner;

public class ATMSimulator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double accountBalance = 1000.00; // Starting balance
        int userChoice;

        System.out.println("Welcome to Simple ATM Simulator");

        do {
            System.out.println("\nPlease choose an option:");
            System.out.print("1. Check Balance\t");
            System.out.print("2. Deposit\t");
            System.out.print("3. Withdraw\t");
            System.out.print("4. Exit\n");
            System.out.print("Enter your choice: ");
            userChoice = scanner.nextInt();

            switch (userChoice) {
                case 1:
                    System.out.println("Your current balance is: $" + accountBalance);
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: $");
                    double depositAmount = scanner.nextDouble();
                    if (depositAmount > 0) {
                        accountBalance += depositAmount;
                        System.out.println("Deposit successful.");
                    } else {
                        System.out.println("Invalid amount. Please enter a positive value.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: $");
                    double withdrawAmount = scanner.nextDouble();
                    if (withdrawAmount > 0 && withdrawAmount <= accountBalance) {
                        accountBalance -= withdrawAmount;
                        System.out.println("Withdrawal successful.");
                    } else {
                        System.out.println("Invalid amount or insufficient balance.");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1 to 4.");
            }

        } while (userChoice != 4);

        scanner.close();
    }
}
