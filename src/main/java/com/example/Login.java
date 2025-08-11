package com.example;
import java.util.Scanner;

public class Login {
    Scanner sc = new Scanner(System.in);

    public void login(BankAccount account) {
        System.out.print("Enter your account number: ");
        String An = sc.nextLine();

        System.out.print("Enter your password: ");
        String pwd = sc.nextLine();

        if (An.equals(account.getAccountNumber()) && pwd.equals(account.getPassword())) {
            System.out.println("Login successful!");
            System.out.println("Enter your option: \n1. Check Balance \n2. Withdraw");
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.println("Your Balance is: " + account.getBalance());
                    break;

                case 2:
                    System.out.println("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    if (withdrawAmount <= account.getBalance()) {
                        account.setBalance(account.getBalance() - withdrawAmount);
                        System.out.println("Withdraw Successful");
                        System.out.println("Your New Balance is: " + account.getBalance());
                    } else {
                        System.out.println("Insufficient Balance");
                    }
                    break;

                default:
                    System.out.println("Invalid option selected. Please try again.");
                    break;
            }
        } else {
            System.out.println("Invalid account number or password!");
        }
    }
}
