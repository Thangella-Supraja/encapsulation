package com.example;

public class Main {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        Login login = new Login();

        bankAccount.setAccountNumber("123456789");
        bankAccount.setPassword("9669");
        bankAccount.setBalance(5000.0);

        login.login(bankAccount);
    }
}


