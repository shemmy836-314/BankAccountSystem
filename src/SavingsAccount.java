import java.math.BigDecimal;
import java.math.RoundingMode;

public class SavingsAccount extends Account {
    public static final BigDecimal MINIMUM_BALANCE = new BigDecimal("1000.00");
    public static final BigDecimal ANNUAL_INTEREST_RATE = new BigDecimal("0.04");

    public SavingsAccount(String number, String holder, BigDecimal openingBalance) {
        super(number, holder, openingBalance);
        if (openingBalance.compareTo(MINIMUM_BALANCE) < 0)
            throw new IllegalArgumentException("Savings account must start with at least 1000.00.");
    }

    @Override protected boolean isAllowedBalance(BigDecimal proposedBalance) {
        return proposedBalance.compareTo(MINIMUM_BALANCE) >= 0;
    }

    public void applyInterest() {
        BigDecimal interest = getBalance().multiply(ANNUAL_INTEREST_RATE).setScale(2, RoundingMode.HALF_UP);
        credit(interest, "INTEREST");
    }
}
