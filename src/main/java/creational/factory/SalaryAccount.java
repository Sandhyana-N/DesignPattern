package main.java.creational.factory;

public class SalaryAccount implements BankAccount{
    @Override
    public void displayAccountType() {
        System.out.println("Account Type : Salary Account");
    }
}
