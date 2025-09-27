interface Loanable {
    void applyForLoan(double amount);

    boolean calculateLoanEligibility();
}

abstract class BankAccount {
    private String accountNumber;
    private String holderName;
    protected double balance;

    public BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(holderName + " deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println(holderName + " withdrew: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    public abstract double calculateInterest();
}

class SavingsAccount extends BankAccount implements Loanable {
    private double interestRate = 0.04;

    public SavingsAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * interestRate;
    }

    @Override
    public void applyForLoan(double amount) {
        System.out.println("Loan application submitted for: " + amount + " by " + getHolderName());
    }

    @Override
    public boolean calculateLoanEligibility() {
        return getBalance() >= 5000;
    }
}

class CurrentAccount extends BankAccount implements Loanable {
    private double interestRate = 0.02;

    public CurrentAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * interestRate;
    }

    @Override
    public void applyForLoan(double amount) {
        System.out.println("Loan request submitted for: " + amount + " by " + getHolderName());
    }

    @Override
    public boolean calculateLoanEligibility() {
        return getBalance() >= 10000;
    }
}

public class BankingSystem {
    public static void main(String[] args) {
        BankAccount acc1 = new SavingsAccount("S123", "Simran", 8000);
        BankAccount acc2 = new CurrentAccount("C456", "Raghav", 15000);

        acc1.deposit(2000);
        acc1.withdraw(3000);
        System.out.println(acc1.getHolderName() + " Interest: " + acc1.calculateInterest());

        acc2.deposit(5000);
        acc2.withdraw(2000);
        System.out.println(acc2.getHolderName() + " Interest: " + acc2.calculateInterest());
        Loanable loanAcc1 = (Loanable) acc1;
        loanAcc1.applyForLoan(20000);
        System.out.println("Loan eligibility for " + acc1.getHolderName() + ": " + loanAcc1.calculateLoanEligibility());

        Loanable loanAcc2 = (Loanable) acc2;
        loanAcc2.applyForLoan(50000);
        System.out.println("Loan eligibility for " + acc2.getHolderName() + ": " + loanAcc2.calculateLoanEligibility());
    }
}
