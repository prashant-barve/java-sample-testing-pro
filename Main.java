import java.util.logging.*;

public class Main {
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        // Configure logger
        Logger root = Logger.getLogger("");
        root.setLevel(Level.INFO);
        for (Handler h : root.getHandlers()) {
            h.setLevel(Level.INFO);
        }

        Bank bank = new Bank("City Bank");
        StudentAccount a1 = new StudentAccount("S-1001", 500, "Nandi");
        StudentAccount a2 = new StudentAccount("S-1002", 120, "Asha");

        bank.addAccount(a1);
        bank.addAccount(a2);

        Teacher teacher = new Teacher("Mr. Rao");

        try {
            // For loop: attempt to process 3 students' fee payments
            String[] studentIds = {"S-1001", "S-1002", "S-9999"};
            double[] fees = {70, 60, 10};

            for (int i = 0; i < studentIds.length; i++) {
                String id = studentIds[i];
                double fee = fees[i];

                Account acc = bank.findById(id);
                if (acc == null) {
                    logger.warning("No account for student id: " + id);
                    continue;
                }

                // If-else: decide which teacher credit to apply
                int credit = (fee >= 60) ? 5 : 2;
                teacher.issueReceipt(acc, fee, credit);

                // While loop: keep collecting a small extra fee until balance condition
                while (acc.getBalance() < 150) {
                    logger.info("Low balance for " + acc.getOwnerName() + ", topping up by 20");
                    bank.deposit(acc.getId(), 20);

                    // break protection
                    if (acc.getBalance() > 230) break;
                }

                // Try-catch: risky operation (withdraw fee)
                try {
                    bank.withdraw(acc.getId(), fee);
                    logger.info("Processed fee for " + acc.getOwnerName() + ", fee=" + fee);
                } catch (InsufficientFundsException ex) {
                    logger.severe("Payment failed for " + acc.getOwnerName() + ": " + ex.getMessage());
                }
            }

            logger.info("Final summary:");
            for (Account acc : bank.getAllAccounts()) {
                logger.info(acc.getId() + " | owner=" + acc.getOwnerName() + " | balance=" + acc.getBalance());
            }
        } catch (Exception e) {
            logger.severe("Unexpected error: " + e.getMessage());
        }
    }
}

