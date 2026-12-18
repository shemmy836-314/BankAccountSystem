import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class Transaction {
    private final LocalDateTime dateTime;
    private final String type;
    private final BigDecimal amount;
    private final BigDecimal balanceAfter;

    public Transaction(String type, BigDecimal amount, BigDecimal balanceAfter) {
        this.dateTime = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }
    public LocalDateTime getDateTime() { return dateTime; }
    public String getType() { return type; }
    public BigDecimal getAmount() { return amount; }
    public BigDecimal getBalanceAfter() { return balanceAfter; }

    @Override public String toString() {
        return dateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
                + " | " + type + " | amount=" + amount.toPlainString()
                + " | balance after=" + balanceAfter.toPlainString();
    }
}
