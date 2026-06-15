package main.java.behavioral;

//Observer
public class EmailObserver implements AccountObserver{

    @Override
    public void notify(long accountNumber, double balance){
        System.out.println("Email : A transaction has been made from your account : "+ accountNumber +
                "and the available balance is : "+ balance);
    }
}
