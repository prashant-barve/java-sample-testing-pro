import java.util.*;
import java.util.logging.*;

class Bank {
    private final String name;
    private final Map<String, Account> accounts = new HashMap<>();
    private static final Logger logger = Logger.getLogger(Bank.class.getName());

    Bank(String name) {
        this.name = name;
    }

    void addAccount(Account acc) {
        accounts.put(acc.getId(), acc);
        logger.info("Added account to " + name + ": " + acc.getId());
    }

    Account findById(String id) {
        return accounts.get(id);
    }

    List<Account> getAllAccounts() {
        return new ArrayList<>(accounts.values());
    }

    void deposit(String id, double amount) {
        Account acc = accounts.get(id);
        if (acc == null) throw new IllegalArgumentException("Unknown account: " + id);
        acc.credit(amount);
        logger.info("Deposited " + amount + " to " + id);
    }

    void withdraw(String id, double amount) throws InsufficientFundsException {
        Account acc = accounts.get(id);
        if (acc == null) throw new IllegalArgumentException("Unknown account: " + id);
        // simulate possible failure
        if (amount <= 0) throw new IllegalArgumentException("Withdraw amount must be positive");

        if (acc.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient balance. Have=" + acc.getBalance() + ", need=" + amount);
        }
        acc.debit(amount);
        logger.info("Withdrew " + amount + " from " + id);
    }
}

class Teacher {
    private final String teacherName;
    private static final Logger logger = Logger.getLogger(Teacher.class.getName());

    Teacher(String teacherName) {
        this.teacherName = teacherName;
    }

    void issueReceipt(Account acc, double fee, int creditPoints) {
        String msg = teacherName + " issued receipt to " + acc.getOwnerName() + ". fee=" + fee
                + ", creditPoints=" + creditPoints;
        logger.info(msg);

        // If creditPoints high, add a tiny bonus
        if (creditPoints >= 5) {
            acc.credit(10);
            logger.info("Bonus granted to " + acc.getOwnerName() + "+10");
        } else {
            logger.info("No bonus for " + acc.getOwnerName());
        }
    }
}

abstract class Account {
    private final String id;
    private final String ownerName;
    private double balance;

    Account(String id, String ownerName, double startingBalance) {
        this.id = id;
        this.ownerName = ownerName;
        this.balance = startingBalance;
    }

    String getId() {
        return id;
    }

    String getOwnerName() {
        return ownerName;
    }

    double getBalance() {
        return balance;
    }

    void credit(double amount) {
        balance += amount;
    }

    void debit(double amount) {
        balance -= amount;
    }
}

class StudentAccount extends Account {
    StudentAccount(String id, double startingBalance, String ownerName) {
        super(id, ownerName, startingBalance);
    }
}

class InsufficientFundsException extends Exception {
    InsufficientFundsException(String message) {
        super(message);
    }
}

