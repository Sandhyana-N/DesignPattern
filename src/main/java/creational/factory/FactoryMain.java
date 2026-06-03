package main.java.creational.factory;

import java.util.Objects;

public class FactoryMain {

    public static void main(String[] args){
        BankAccount account = FactoryHelper.createBankAccount("SAVINGS");
        if(Objects.nonNull(account)) {
            account.displayAccountType();
        }
    }
}
