package main.java.creational.factory;

public class SavingAccount implements BankAccount{

    @Override
    public void displayAccountType(){
        System.out.println("Account Type : Savings Account");
    }
}
