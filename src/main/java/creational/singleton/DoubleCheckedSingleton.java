package main.java.singleton;

// Double Checked Locking
public class DoubleCheckedSingleton {

    private static volatile DoubleCheckedSingleton instance;

    private DoubleCheckedSingleton(){}

    public static DoubleCheckedSingleton getInstance(){

        if(instance == null){
            synchronized (DoubleCheckedSingleton.class){
                if(instance == null){
                    instance = new DoubleCheckedSingleton();
                }
            }
        }
        return instance;
    }

    public static void main(String[] args){
        DoubleCheckedSingleton singleton = DoubleCheckedSingleton.getInstance();
    }
}
