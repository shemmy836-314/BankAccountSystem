import java.math.BigDecimal;

public class CurrentAccount extends Account {
    public static final BigDecimal OVERDRAFT_LIMIT = new BigDecimal("-10000.00");

    public CurrentAccount(String number, String holder, BigDecimal openingBalance) {
        super(number, holder, openingBalance);
        if (openingBalance.compareTo(OVERDRAFT_LIMIT) < 0)
            throw new IllegalArgumentException("Opening balance cannot be below -10000.00.");
    }

    @Override protected boolean isAllowedBalance(BigDecimal proposedBalance) {
        return proposedBalance.compareTo(OVERDRAFT_LIMIT) >= 0;
    }
}
