package main.java.creational.factory;

import java.util.Locale;
import java.util.Objects;

/*
   Why Factory Design Pattern?
   This centralizes the Object creation logic,
   allows you to instantiate Object without exposing the instantiation logic to the client.
*/

public class FactoryHelper {

    public static BankAccount createBankAccount(String accountType){

        if(Objects.isNull(accountType)){
           return null;
        }

        String accountTypeFinal = accountType.toLowerCase(Locale.ROOT);

        switch (accountTypeFinal){
            case "savings":
                return new SavingAccount();
            case "current":
                return new CurrentAccount();
            case "salary":
                return new SalaryAccount();
            default:
                throw new IllegalArgumentException("Invalid AccountType");
        }


    }


}
