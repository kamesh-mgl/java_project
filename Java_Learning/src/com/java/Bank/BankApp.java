package com.java.Bank;
import java.util.*;

/**
 * Single-file Java banking application demonstrating OOP:
 * - Multiple customers, each can have multiple accounts
 * - Account types: SavingsAccount, CurrentAccount (inheritance + polymorphism)
 * - Transactions (composition)
 * - Transfers between accounts
 * - Basic authentication with PIN
 * - Custom exceptions for validations
 *
 * To run: save as BankApp.java and run:
 *   javac BankApp.java
 *   java BankApp
 */
public class BankApp {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.demoSeed(); // optional demo data; comment out if not needed
        bank.run();
    }
}

/* --------------------------- Bank (Manager) --------------------------- */
class Bank {
    private final Map<String, Customer> customersById = new HashMap<>(); // customerId -> Customer
    private final Map<String, Account> accountsByNumber = new HashMap<>(); // accNum -> Account
    private final Scanner sc = new Scanner(System.in);
    private long accSequence = 1000000000L;
    private long custSequence = 1000L;

    public void run() {
        boolean running = true;
        while (running) {
            showMenu();
            int ch = safeInt();
            switch (ch) {
                case 1 -> createCustomer();
                case 2 -> openAccountForCustomer();
                case 3 -> showCustomerDetails();
                case 4 -> deposit();
                case 5 -> withdraw();
                case 6 -> transfer();
                case 7 -> printMiniStatement();
                case 8 -> listAllCustomers();
                case 9 -> running = false;
                default -> System.out.println("Invalid choice.");
            }
            System.out.println();
        }
        System.out.println("Exiting. Bye!");
    }

    private void showMenu() {
        System.out.println("=== Simple Bank ===");
        System.out.println("1. Create customer");
        System.out.println("2. Open account for customer");
        System.out.println("3. Show customer & accounts");
        System.out.println("4. Deposit");
        System.out.println("5. Withdraw");
        System.out.println("6. Transfer between accounts");
        System.out.println("7. Mini statement (last 5 txns)");
        System.out.println("8. List all customers");
        System.out.println("9. Exit");
        System.out.print("Choice: ");
    }

    /* -------------------- Basic operations -------------------- */
    public void createCustomer() {
        System.out.print("Enter name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter phone: ");
        String phone = sc.nextLine().trim();
        System.out.print("Set a 4-digit numeric PIN for this customer: ");
        String pin = sc.nextLine().trim();
        if (!pin.matches("\\d{4}")) {
            System.out.println("PIN must be 4 digits.");
            return;
        }
        String customerId = "C" + (++custSequence);
        Customer c = new Customer(customerId, name, phone, pin);
        customersById.put(customerId, c);
        System.out.println("Customer created. ID: " + customerId);
    }

    public void openAccountForCustomer() {
        System.out.print("Enter customer ID: ");
        String custId = sc.nextLine().trim();
        Customer c = customersById.get(custId);
        if (c == null) {
            System.out.println("Customer not found.");
            return;
        }
        System.out.println("Select account type: 1.Savings 2.Current");
        int t = safeInt();
        System.out.print("Initial deposit amount: ");
        double init = safeDouble();
        if (init < 0) {
            System.out.println("Invalid amount.");
            return;
        }
        String accNum = nextAccNumber();
        Account acc;
        if (t == 1) {
            System.out.print("Enter annual interest rate (e.g., 4.0): ");
            double r = safeDouble();
            acc = new SavingsAccount(accNum, init, c, r);
        } else {
            System.out.print("Enter overdraft limit: ");
            double od = safeDouble();
            acc = new CurrentAccount(accNum, init, c, od);
        }
        c.addAccount(acc);
        accountsByNumber.put(accNum, acc);
        System.out.println("Account opened. AccNo: " + accNum);
    }

    public void showCustomerDetails() {
        System.out.print("Enter customer ID: ");
        String id = sc.nextLine().trim();
        Customer c = customersById.get(id);
        if (c == null) {
            System.out.println("Customer not found.");
            return;
        }
        System.out.println(c);
        c.printAccountsSummary();
    }

    public void deposit() {
        System.out.print("Enter account number: ");
        String acc = sc.nextLine().trim();
        Account a = accountsByNumber.get(acc);
        if (a == null) { System.out.println("Account not found."); return; }
        System.out.print("Enter amount to deposit: ");
        double amt = safeDouble();
        try {
            a.deposit(amt);
            System.out.println("Deposit successful. Balance: " + a.getBalance());
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void withdraw() {
        System.out.print("Enter account number: ");
        String acc = sc.nextLine().trim();
        Account a = accountsByNumber.get(acc);
        if (a == null) { System.out.println("Account not found."); return; }
        if (!authenticateAccountOwner(a)) return;
        System.out.print("Enter amount to withdraw: ");
        double amt = safeDouble();
        try {
            a.withdraw(amt);
            System.out.println("Withdraw successful. Balance: " + a.getBalance());
        } catch (BankException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void transfer() {
        System.out.print("Enter sender account number: ");
        String from = sc.nextLine().trim();
        Account aFrom = accountsByNumber.get(from);
        if (aFrom == null) { System.out.println("Sender account not found."); return; }
        if (!authenticateAccountOwner(aFrom)) return;

        System.out.print("Enter receiver account number: ");
        String to = sc.nextLine().trim();
        Account aTo = accountsByNumber.get(to);
        if (aTo == null) { System.out.println("Receiver account not found."); return; }

        System.out.print("Enter amount to transfer: ");
        double amt = safeDouble();
        if (amt <= 0) { System.out.println("Amount must be positive."); return; }

        try {
            // perform transfer atomically (simple)
            aFrom.withdraw(amt);       // may throw
            aTo.deposit(amt);
            Transaction t1 = new Transaction(TransactionType.TRANSFER_DEBIT, amt, aFrom.getBalance());
            Transaction t2 = new Transaction(TransactionType.TRANSFER_CREDIT, amt, aTo.getBalance());
            aFrom.addTransaction(t1);
            aTo.addTransaction(t2);
            System.out.println("Transfer successful.");
            System.out.println("Sender balance: " + aFrom.getBalance());
            System.out.println("Receiver balance: " + aTo.getBalance());
        } catch (BankException e) {
            System.out.println("Transfer failed: " + e.getMessage());
        }
    }

    public void printMiniStatement() {
        System.out.print("Enter account number: ");
        String acc = sc.nextLine().trim();
        Account a = accountsByNumber.get(acc);
        if (a == null) { System.out.println("Account not found."); return; }
        a.printMiniStatement(5);
    }

    public void listAllCustomers() {
        if (customersById.isEmpty()) {
            System.out.println("No customers.");
            return;
        }
        System.out.println("Customers:");
        for (Customer c : customersById.values()) {
            System.out.println(c.shortInfo());
        }
    }

    /* -------------------- Utilities -------------------- */
    private String nextAccNumber() {
        return "A" + (++accSequence);
    }

    private boolean authenticateAccountOwner(Account a) {
        System.out.print("Authenticate. Enter customer ID owning this account: ");
        String cid = sc.nextLine().trim();
        Customer c = customersById.get(cid);
        if (c == null) {
            System.out.println("Customer not found.");
            return false;
        }
        if (!c.ownsAccount(a.getAccountNumber())) {
            System.out.println("This account is not owned by the provided customer ID.");
            return false;
        }
        System.out.print("Enter PIN: ");
        String pin = sc.nextLine().trim();
        if (!c.verifyPin(pin)) {
            System.out.println("Invalid PIN.");
            return false;
        }
        return true;
    }

    private int safeInt() {
        try {
            String s = sc.nextLine().trim();
            return Integer.parseInt(s);
        } catch (Exception e) {
            return -1;
        }
    }

    private double safeDouble() {
        try {
            String s = sc.nextLine().trim();
            return Double.parseDouble(s);
        } catch (Exception e) {
            return -1;
        }
    }

    /* -------------------- Demo seed data -------------------- */
    public void demoSeed() {
        // create two customers with accounts for quick demo/testing
        Customer c1 = new Customer("C" + (++custSequence), "Alice", "9991110001", "1234");
        Customer c2 = new Customer("C" + (++custSequence), "Bob", "9992220002", "2222");

        Account s1 = new SavingsAccount(nextAccNumber(), 10000, c1, 4.0);
        Account cA = new CurrentAccount(nextAccNumber(), 5000, c2, 2000);

        c1.addAccount(s1);
        c2.addAccount(cA);

        accountsByNumber.put(s1.getAccountNumber(), s1);
        accountsByNumber.put(cA.getAccountNumber(), cA);

        customersById.put(c1.getCustomerId(), c1);
        customersById.put(c2.getCustomerId(), c2);

        // seed transactions
        s1.addTransaction(new Transaction(TransactionType.DEPOSIT, 10000, s1.getBalance()));
        cA.addTransaction(new Transaction(TransactionType.DEPOSIT, 5000, cA.getBalance()));
    }
}

/* --------------------------- Customer --------------------------- */
class Customer {
    private final String customerId;
    private final String name;
    private final String phone;
    private final String pin; // simple PIN auth for demo
    private final Map<String, Account> accounts = new HashMap<>();

    public Customer(String customerId, String name, String phone, String pin) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.pin = pin;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }

    public void addAccount(Account acc) {
        accounts.put(acc.getAccountNumber(), acc);
    }

    public boolean ownsAccount(String accNum) {
        return accounts.containsKey(accNum);
    }

    public boolean verifyPin(String provided) {
        return pin.equals(provided);
    }

    public void printAccountsSummary() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts for this customer.");
            return;
        }
        System.out.println("Accounts:");
        for (Account a : accounts.values()) {
            System.out.printf("  %s - %s - Balance: %.2f%n", a.getAccountNumber(), a.getClass().getSimpleName(), a.getBalance());
        }
    }

    @Override
    public String toString() {
        return "Customer ID: " + customerId + ", Name: " + name + ", Phone: " + phone;
    }

    public String shortInfo() {
        return customerId + " | " + name + " | Accounts: " + accounts.size();
    }
}

/* --------------------------- Account (abstract) --------------------------- */
abstract class Account {
    private final String accountNumber;
    protected double balance;
    private final Customer owner;
    private final LinkedList<Transaction> transactions = new LinkedList<>();

    public Account(String accountNumber, double initialBalance, Customer owner) {
        this.accountNumber = accountNumber;
        this.balance = Math.max(0.0, initialBalance);
        this.owner = owner;
    }

    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    public Customer getOwner() { return owner; }

    public void deposit(double amount) throws BankException {
        if (amount <= 0) throw new BankException("Deposit amount must be positive.");
        balance += amount;
        Transaction t = new Transaction(TransactionType.DEPOSIT, amount, balance);
        addTransaction(t);
    }

    public void withdraw(double amount) throws BankException {
        if (amount <= 0) throw new BankException("Withdraw amount must be positive.");
        if (!canWithdraw(amount)) throw new BankException("Insufficient funds or withdrawal rules violated.");
        balance -= amount;
        Transaction t = new Transaction(TransactionType.WITHDRAW, amount, balance);
        addTransaction(t);
    }

    protected abstract boolean canWithdraw(double amount);

    public void addTransaction(Transaction t) {
        transactions.addFirst(t); // newest first
        // keep history reasonable (optional) - we keep all for now
    }

    public List<Transaction> recentTransactions(int n) {
        List<Transaction> out = new ArrayList<>();
        Iterator<Transaction> it = transactions.iterator();
        int i = 0;
        while (it.hasNext() && i < n) { out.add(it.next()); i++; }
        return out;
    }

    public void printMiniStatement(int n) {
        System.out.println("Mini Statement for " + accountNumber + " (" + getClass().getSimpleName() + ")");
        List<Transaction> list = recentTransactions(n);
        if (list.isEmpty()) {
            System.out.println(" No transactions.");
            return;
        }
        for (Transaction t : list) System.out.println(" " + t);
    }
}

/* --------------------------- SavingsAccount --------------------------- */
class SavingsAccount extends Account {
    private final double annualInterestRate;
    private final double withdrawLimitPerDay = 50000; // example limit

    public SavingsAccount(String accountNumber, double initialBalance, Customer owner, double annualInterestRate) {
        super(accountNumber, initialBalance, owner);
        this.annualInterestRate = annualInterestRate;
    }

    @Override
    protected boolean canWithdraw(double amount) {
        // cannot withdraw more than balance
        return amount <= getBalance() && amount <= withdrawLimitPerDay;
    }

    public double calculateAnnualInterest() {
        return getBalance() * (annualInterestRate / 100.0);
    }

    @Override
    public String toString() {
        return "SavingsAccount[" + getAccountNumber() + "] Balance: " + getBalance() + " Rate: " + annualInterestRate;
    }
}

/* --------------------------- CurrentAccount --------------------------- */
class CurrentAccount extends Account {
    private final double overdraftLimit;

    public CurrentAccount(String accountNumber, double initialBalance, Customer owner, double overdraftLimit) {
        super(accountNumber, initialBalance, owner);
        this.overdraftLimit = Math.max(0, overdraftLimit);
    }

    @Override
    protected boolean canWithdraw(double amount) {
        // allow negative balance up to overdraftLimit
        return (getBalance() - amount) >= -overdraftLimit;
    }

    @Override
    public String toString() {
        return "CurrentAccount[" + getAccountNumber() + "] Balance: " + getBalance() + " Overdraft: " + overdraftLimit;
    }
}

/* --------------------------- Transaction --------------------------- */
enum TransactionType { DEPOSIT, WITHDRAW, TRANSFER_DEBIT, TRANSFER_CREDIT }

class Transaction {
    private static long seq = 1;
    private final String id;
    private final Date date;
    private final TransactionType type;
    private final double amount;
    private final double balanceAfter;

    public Transaction(TransactionType type, double amount, double balanceAfter) {
        this.id = "T" + (seq++);
        this.date = new Date();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %.2f | Bal: %.2f | %s", id, type, amount, balanceAfter, date.toString());
    }
}

/* --------------------------- Exceptions --------------------------- */
class BankException extends Exception {
    public BankException(String message) { super(message); }
}

