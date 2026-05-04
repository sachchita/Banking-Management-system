import java.util.HashMap;
import java.util.Map;
public class BankService {
    private Map<Integer, Account> accounts = new HashMap<>();

    public void createAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
        System.out.println("Account created successfully!");
    }

    public void deposit(int accountNumber, double amount) throws InvalidAccountException {
        Account account = getAccount(accountNumber);
        account.deposit(amount);
        System.out.println("Amount deposited successfully!");
    }

    public void withdraw(int accountNumber, double amount)
            throws InvalidAccountException, InsufficientBalanceException {

        Account account = getAccount(accountNumber);

        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException("Insufficient balance!");
        }
        account.withdraw(amount);
        System.out.println("Amount withdrawn successfully!");
    }

    public void checkBalance(int accountNumber) throws InvalidAccountException {
        Account account = getAccount(accountNumber);
        System.out.println("Current Balance: ₹" + account.getBalance());
    }

    private Account getAccount(int accountNumber) throws InvalidAccountException {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new InvalidAccountException("Invalid account number!");
        }
        return account;
    }
}
