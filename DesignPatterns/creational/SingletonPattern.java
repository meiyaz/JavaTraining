package creational;

/**
 * Singleton Pattern - One instance
 */
class Singleton {
    private static Singleton instance;
    
    private Singleton() {}
    
    public static synchronized Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
    
    public void display() {
        System.out.println("Singleton instance: " + this.hashCode());
    }
}

/**
 * Eager Singleton - Created at class load
 */
class EagerSingleton {
    private static final EagerSingleton instance = new EagerSingleton();
    
    private EagerSingleton() {}
    
    public static EagerSingleton getInstance() {
        return instance;
    }
}

/**
 * Bill Pugh Singleton - Thread-safe, efficient
 */
class BillPughSingleton {
    private BillPughSingleton() {}
    
    private static class SingletonHelper {
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }
    
    public static BillPughSingleton getInstance() {
        return SingletonHelper.INSTANCE;
    }
}

public class SingletonPattern {
    public static void main(String[] args) {
        System.out.println("=== Singleton Pattern ===\n");
        
        Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();
        
        s1.display();
        s2.display();
        System.out.println("Same instance: " + (s1 == s2));
    }
}
