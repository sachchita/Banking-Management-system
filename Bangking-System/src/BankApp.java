import java.util.Scanner;
public class BankApp {
    public static void main(String[] args) {

        BankService bankService = new BankService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Banking Management System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter Customer ID: ");
                        int customerId = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter Account Number: ");
                        int accNo = scanner.nextInt();

                        System.out.print("Enter Initial Balance: ");
                        double balance = scanner.nextDouble();

                        Customer customer = new Customer(customerId, name);
                        Account account = new Account(accNo, customer, balance);
                        bankService.createAccount(account);
                        break;

                    case 2:
                        System.out.print("Enter Account Number: ");
                        int depAcc = scanner.nextInt();

                        System.out.print("Enter Deposit Amount: ");
                        double depAmt = scanner.nextDouble();

                        bankService.deposit(depAcc, depAmt);
                        break;

                    case 3:
                        System.out.print("Enter Account Number: ");
                        int withAcc = scanner.nextInt();

                        System.out.print("Enter Withdrawal Amount: ");
                        double withAmt = scanner.nextDouble();

                        bankService.withdraw(withAcc, withAmt);
                        break;

                    case 4:
                        System.out.print("Enter Account Number: ");
                        int balAcc = scanner.nextInt();

                        bankService.checkBalance(balAcc);
                        break;

                    case 5:
                        System.out.println("Thank you for using Banking System!");
                        scanner.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (InvalidAccountException | InsufficientBalanceException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
