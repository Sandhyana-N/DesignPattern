package main.java.singleton;

//lazy initialization

public class LazySingleton {

    private static LazySingleton instance;

    private LazySingleton(){}

    public static LazySingleton getInstance(){
        if(instance == null){
            instance = new LazySingleton();
        }
        return instance;
    }

    public static void main(String[] args){
        LazySingleton singleton = LazySingleton.getInstance();
    }

}
