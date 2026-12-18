import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Common abstraction for all bank accounts. */
public abstract class Account {
    private final String accountNumber;
    private final String holderName;
    private BigDecimal balance;
    private final List<Transaction> history = new ArrayList<>();

    protected Account(String accountNumber, String holderName, BigDecimal openingBalance) {
        if (accountNumber == null || accountNumber.isBlank()) throw new IllegalArgumentException("Account number is required.");
        if (holderName == null || holderName.isBlank()) throw new IllegalArgumentException("Account holder name is required.");
        validateNonNull(openingBalance, "Opening balance");
        this.accountNumber = accountNumber.trim();
        this.holderName = holderName.trim();
        this.balance = money(openingBalance);
    }

    public final String getAccountNumber() { return accountNumber; }
    public final String getHolderName() { return holderName; }
    public final BigDecimal getBalance() { return balance; }
    public final List<Transaction> getHistory() { return Collections.unmodifiableList(history); }

    public final void deposit(BigDecimal amount) {
        validatePositive(amount);
        balance = money(balance.add(amount));
        record("DEPOSIT", amount);
    }

    public final void withdraw(BigDecimal amount) throws InsufficientFundsException {
        validatePositive(amount);
        BigDecimal after = money(balance.subtract(amount));
        if (!isAllowedBalance(after)) {
            throw new InsufficientFundsException("Withdrawal would exceed this account's balance limit.");
        }
        balance = after;
        record("WITHDRAWAL", amount);
    }

    protected abstract boolean isAllowedBalance(BigDecimal proposedBalance);

    protected final void credit(BigDecimal amount, String transactionType) {
        validatePositive(amount);
        balance = money(balance.add(amount));
        record(transactionType, amount);
    }

    private void record(String type, BigDecimal amount) {
        history.add(new Transaction(type, money(amount), balance));
    }

    /** Atomic transfer: all validation occurs before either balance or history is changed. */
    public static void transfer(Account from, Account to, BigDecimal amount)
            throws InsufficientFundsException {
        if (from == null || to == null) throw new IllegalArgumentException("Both accounts are required.");
        if (from == to) throw new IllegalArgumentException("Source and destination must be different accounts.");
        validatePositive(amount);
        BigDecimal sourceAfter = money(from.balance.subtract(amount));
        if (!from.isAllowedBalance(sourceAfter)) {
            throw new InsufficientFundsException("Transfer refused: source account limit would be exceeded.");
        }
        BigDecimal destinationAfter = money(to.balance.add(amount));
        // Commit only after all checks have passed.
        from.balance = sourceAfter;
        to.balance = destinationAfter;
        from.record("TRANSFER_OUT", amount);
        to.record("TRANSFER_IN", amount);
    }

    protected static void validatePositive(BigDecimal amount) {
        validateNonNull(amount, "Amount");
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }

    protected static BigDecimal money(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_UP);
    }

    private static void validateNonNull(BigDecimal value, String label) {
        if (value == null) throw new IllegalArgumentException(label + " is required.");
    }
}
