package com.atm;

public class ATMOperationsImpl implements ATMOperations {

    private Account account;

    public ATMOperationsImpl(Account account) {
        this.account = account;
    }

    @Override
    public void viewBalance() {
        System.out.println("Available Balance: ₹" + account.getBalance());
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            account.setBalance(account.getBalance() + amount);
            System.out.println("Successfully deposited ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= account.getBalance()) {
            account.setBalance(account.getBalance() - amount);
            System.out.println("Withdrawal successful. Please collect your cash: ₹" + amount);
        } else if (amount > account.getBalance()) {
            System.out.println("Insufficient Balance!");
        } else {
            System.out.println("Invalid withdrawal amount!");
        }
    }
}
