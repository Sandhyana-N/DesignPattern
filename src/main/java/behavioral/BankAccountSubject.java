package main.java.behavioral;

import java.util.ArrayList;
import java.util.List;

// Subject
public class BankAccountSubject {

    List<AccountObserver> accountObserverList = new ArrayList<>();
    private double balance;
    private long accountNumber;

    public BankAccountSubject(long accountNumber, double balance){
        this.balance=balance;
        this.accountNumber=accountNumber;
    }
    public void addAccountObserver(AccountObserver observer){
        accountObserverList.add(observer);
    }

    public void deposit(double amount){
        balance += amount;
        notifyAllObservers();
    }

    public void withdrawal(double amount){
        balance -= amount;
        notifyAllObservers();
    }

    public void notifyAllObservers(){
        for(AccountObserver observer: accountObserverList){
            observer.notify(accountNumber, balance);
        }
    }
}
