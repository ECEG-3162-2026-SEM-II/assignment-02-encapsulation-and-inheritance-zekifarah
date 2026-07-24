package com.jju;

public class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountHolder, double initialBalance, double interestRate) {
        super(accountHolder, initialBalance);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        if (interestRate > 0.0 && balance > 0.0) {
            double interest = balance * interestRate;
            deposit(interest);
        }
    }

    public double getInterestRate() {
        return interestRate;
    }
}

