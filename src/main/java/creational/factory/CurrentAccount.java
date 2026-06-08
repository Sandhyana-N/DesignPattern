package main.java.creational.factory;

public class CurrentAccount implements BankAccount{

    @Override
    public void displayAccountType(){
        System.out.println("Account Type : Current Account");
    }
}
