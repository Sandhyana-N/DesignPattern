package main.java.singleton;

// Bill Pugh static inner class

public class BillPughSingleton {

    private BillPughSingleton(){}

    public static class Helper{
            public static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }

    public static BillPughSingleton getInstace(){
        return Helper.INSTANCE;
    }

    public static void main(String[] args){
        BillPughSingleton singleton = BillPughSingleton.getInstace();

    }

}
