package main.java.behavioral;

public class BankingApp {

    public static void main(String[] args){
        //create a bank account with initial balance as 1000
        BankAccountSubject account = new BankAccountSubject(98725364726L,1000.00);

        // subscribe for notification
        account.addAccountObserver(new EmailObserver());

        // deposit 3500 --> notification will be triggered
        account.deposit(3500.00);
        account.withdrawal(2000.00);

    }
}
