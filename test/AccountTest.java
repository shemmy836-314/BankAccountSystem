import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class AccountTest {
    private BigDecimal m(String n) { return new BigDecimal(n); }

    @Test void depositIncreasesBalanceAndRecordsHistory() {
        Account a = new SavingsAccount("S1", "Asha", m("5000.00"));
        a.deposit(m("2000.00"));
        assertEquals(0, m("7000.00").compareTo(a.getBalance()));
        assertEquals("DEPOSIT", a.getHistory().get(0).getType());
    }

    @Test void zeroAndNegativeDepositsAreRejected() {
        Account a = new SavingsAccount("S1", "Asha", m("5000.00"));
        assertThrows(IllegalArgumentException.class, () -> a.deposit(m("0")));
        assertThrows(IllegalArgumentException.class, () -> a.deposit(m("-50")));
        assertEquals(0, m("5000.00").compareTo(a.getBalance()));
    }

    @Test void savingsWithdrawalBelowMinimumIsRejectedWithoutChange() {
        Account a = new SavingsAccount("S1", "Asha", m("7000.00"));
        assertThrows(InsufficientFundsException.class, () -> a.withdraw(m("6500.00")));
        assertEquals(0, m("7000.00").compareTo(a.getBalance()));
        assertTrue(a.getHistory().isEmpty());
    }

    @Test void savingsWithdrawalToExactMinimumIsAllowed() throws Exception {
        Account a = new SavingsAccount("S1", "Asha", m("7000.00"));
        a.withdraw(m("6000.00"));
        assertEquals(0, m("1000.00").compareTo(a.getBalance()));
    }

    @Test void currentAccountAllowsWithdrawalWithinOverdraftLimit() throws Exception {
        Account a = new CurrentAccount("C1", "Ravi", m("2000.00"));
        a.withdraw(m("11000.00"));
        assertEquals(0, m("-9000.00").compareTo(a.getBalance()));
    }

    @Test void withdrawalBeyondOverdraftIsRejectedWithoutChange() {
        Account a = new CurrentAccount("C1", "Ravi", m("-9000.00"));
        assertThrows(InsufficientFundsException.class, () -> a.withdraw(m("1500.00")));
        assertEquals(0, m("-9000.00").compareTo(a.getBalance()));
    }

    @Test void successfulTransferUpdatesBothAccountsAndHistory() throws Exception {
        Account from = new SavingsAccount("S2", "Asha", m("10000.00"));
        Account to = new CurrentAccount("C2", "Ravi", m("0.00"));
        Account.transfer(from, to, m("3000.00"));
        assertEquals(0, m("7000.00").compareTo(from.getBalance()));
        assertEquals(0, m("3000.00").compareTo(to.getBalance()));
        assertEquals("TRANSFER_OUT", from.getHistory().get(0).getType());
        assertEquals("TRANSFER_IN", to.getHistory().get(0).getType());
    }

    @Test void failedTransferLeavesBothAccountsAndHistoriesUnchanged() {
        Account from = new SavingsAccount("S3", "Asha", m("1500.00"));
        Account to = new CurrentAccount("C3", "Ravi", m("0.00"));
        assertThrows(InsufficientFundsException.class, () -> Account.transfer(from, to, m("1000.00")));
        assertEquals(0, m("1500.00").compareTo(from.getBalance()));
        assertEquals(0, m("0.00").compareTo(to.getBalance()));
        assertTrue(from.getHistory().isEmpty());
        assertTrue(to.getHistory().isEmpty());
    }

    @Test void savingsInterestAddsFourPercent() {
        SavingsAccount a = new SavingsAccount("S4", "Asha", m("10000.00"));
        a.applyInterest();
        assertEquals(0, m("10400.00").compareTo(a.getBalance()));
        assertEquals("INTEREST", a.getHistory().get(0).getType());
    }
}
