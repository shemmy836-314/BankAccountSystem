# Bank Account System with OOP

A Java 21 console application demonstrating abstraction, encapsulation, inheritance, polymorphism, custom exceptions, `BigDecimal`, transaction history, and transfers.

## Requirements

- JDK 21 (or compatible newer JDK)
- VS Code or another Java editor
- No Maven required

## Project structure

```text
BankAccountSystem/
├── src/
│   ├── Account.java
│   ├── SavingsAccount.java
│   ├── CurrentAccount.java
│   ├── Transaction.java
│   ├── InsufficientFundsException.java
│   ├── Bank.java
│   └── Main.java
├── test/
│   └── AccountTest.java
└── README.md
```

## Compile and run the application (Windows)

Open a terminal in the `BankAccountSystem` folder:

```powershell
javac -d out src\*.java
java -cp out Main
```

## JUnit 5 tests without Maven

The test source uses JUnit 5. Download the JUnit Platform Console Standalone JAR from the official JUnit 5 download page:
https://junit.org/junit5/

Save the downloaded file in the project folder as `junit-platform-console-standalone.jar`.

Compile application and tests:

```powershell
javac -d out src\*.java
javac -cp "out;junit-platform-console-standalone.jar" -d out test\AccountTest.java
```

Run tests:

```powershell
java -jar junit-platform-console-standalone.jar execute --class-path out --scan-class-path
```

The JUnit JAR is not included in this ZIP; download it from the official JUnit website.

## Implemented rules

- `Account` is abstract. Account number, holder name, and balance are private.
- `SavingsAccount` must maintain at least 1,000.00 and earns 4% annual interest.
- `CurrentAccount` supports an overdraft down to -10,000.00.
- Deposits and withdrawals must be greater than zero.
- A refused withdrawal throws `InsufficientFundsException` and changes nothing.
- Transfers validate before committing either balance; a failed transfer changes neither account nor history.
- Money is stored as `BigDecimal`, not `double`.
- Each transaction records date/time, type, amount, and resulting balance.

## Menu

1. Open account
2. List accounts
3. Deposit
4. Withdraw
5. Transfer
6. Print statement
7. Apply savings interest
0. Exit

## GitHub submission

1. Create a new public repository on GitHub.
2. Add the contents of this project folder (not the ZIP itself).
3. Commit and push the files.
4. Check that `src`, `test`, and `README.md` are visible in the repository.
