package com.example.atm;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Account {
    private int customerID;
    private int customerPin;
    private double checkingBalance = 2000;
    private double savingsBalance = 15000;

    Scanner input = new Scanner(System.in);
    DecimalFormat moneyFormat = new DecimalFormat("'S'###,##0.00");

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public void setCustomerPin(int customerPin) {
        this.customerPin = customerPin;
    }

    public int getCustomerID() {
        return customerID;
    }

    public int getCustomerPin() {
        return customerPin;
    }

    public double getCheckingBalance() {
        return checkingBalance;
    }

    public double getSavingsBalance() {
        return savingsBalance;
    }

    public double calcCheckingAfterDeposit(double amount){
        checkingBalance += amount;
        return checkingBalance;
    }

    public double calcCheckingAfterWithdraw(double amount){
        checkingBalance -= amount;
        return checkingBalance;
    }

    public double calcSavingsAfterDeposit(double amount){
        savingsBalance += amount;
        return savingsBalance;
    }

    public double calcSavingsAfterWithdraw(double amount){
        savingsBalance -= amount;
        return savingsBalance;
    }

    public void getCheckingWithdraw(){
        System.out.println("Your Checking Account Balance is " + moneyFormat.format(checkingBalance));
        System.out.println("Enter the amount you want to withdraw from Checking Account:");
        double amount = input.nextDouble();

        if((checkingBalance - amount) >= 0)
            System.out.println("Your new Checking Account balance is " + moneyFormat.format(calcCheckingAfterWithdraw(amount)));
        else {
            System.out.println("Insufficient Funds! Please enter an amount lesser than your balance...");
            getCheckingWithdraw();
        }
    }

    public void getCheckingDeposit(){
        System.out.println("Your Checking Account Balance is " + moneyFormat.format(checkingBalance));
        System.out.println("Enter the amount you want to deposit to Checking Account:");
        double amount = input.nextDouble();

        if((checkingBalance + amount) >= 0)
            System.out.println("Your new Checking Account balance is " + moneyFormat.format(calcCheckingAfterDeposit(amount)));
        else {
            System.out.println("Please enter an valid amount...");
            getCheckingDeposit();
        }
    }

    public void getSavingsWithdraw(){
        System.out.println("Your Savings Account Balance is " + moneyFormat.format(savingsBalance));
        System.out.println("Enter the amount you want to withdraw from Savings Account:");
        double amount = input.nextDouble();

        if((checkingBalance - amount) >= 0)
            System.out.println("Your new Savings Account balance is " + moneyFormat.format(calcSavingsAfterWithdraw(amount)));
        else {
            System.out.println("Insufficient Funds! Please enter an amount lesser than your balance...");
            getSavingsWithdraw();
        }
    }

    public void getSavingsDeposit(){
        System.out.println("Your Savings Account Balance is " + moneyFormat.format(savingsBalance));
        System.out.println("Enter the amount you want to deposit to Savings Account:");
        double amount = input.nextDouble();

        if((checkingBalance + amount) >= 0)
            System.out.println("Your new Savings Account balance is " + moneyFormat.format(calcSavingsAfterDeposit(amount)));
        else {
            System.out.println("Please enter an valid amount...");
            getSavingsDeposit();
        }
    }
}
