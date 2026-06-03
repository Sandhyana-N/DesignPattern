package main.java.creational.builder;

/*
   why use Bilder pattern ?
   you do not have to write multiple constructors with different combination of parameters.
   Note : To eliminate all the boilerplate code below we can use Lombok annotation @Builder
*/
public class Account {
    private final String accountName;
    private final String accountNumber;
    private final String accountType;

    private Account(Builder builder){
        this.accountName = builder.accountName;
        this.accountNumber = builder.accountNumber;
        this.accountType = builder.accountType;
    }

    public String getAccountName(){
        return this.accountName;
    }

    public String getAccountNumber(){
        return this.accountNumber;
    }

    public String getAccountType(){
        return this.accountType;
    }

    public static class Builder{
        public String accountName;
        public String accountNumber;
        public String accountType;

        public Builder setAccountName(String accountName){
            this.accountName = accountName;
            return this;
        }

        public Builder setAccountNumber(String accountNumber){
            this.accountNumber = accountNumber;
            return this;
        }

        public Builder setAccountType(String accountType){
            this.accountType = accountType;
            return this;
        }

        public Account build(){
            return new Account(this);
        }
    }

    public static void main(String[] args){
        Account account = new Account.Builder()
                .setAccountType("Savings")
                .setAccountName("Sandhyana N")
                .setAccountNumber("123452434")
                .build();

        System.out.println("Account Details as follows: " + "\n Account Name: "+account.getAccountName() + "\n Account Number: " +
                account.getAccountNumber() + "\n Account Type: " + account.getAccountType());

    }
}
