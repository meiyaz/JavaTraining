package com.training.javaee;

/**
 * Simple Dependency Injection Container
 * 
 * Topics:
 * 1. IoC (Inversion of Control) principle
 * 2. Dependency Injection concept
 * 3. Service locator pattern
 */

// Service interface
interface UserService {
    void saveUser(String userName);
    String getUser(String userId);
}

// Implementation
class UserServiceImpl implements UserService {
    private UserRepository repository;
    
    public UserServiceImpl(UserRepository repository) {
        this.repository = repository;
    }
    
    @Override
    public void saveUser(String userName) {
        repository.save(userName);
    }
    
    @Override
    public String getUser(String userId) {
        return repository.getById(userId);
    }
}

// Repository interface
interface UserRepository {
    void save(String user);
    String getById(String id);
}

// Repository implementation
class UserRepositoryImpl implements UserRepository {
    @Override
    public void save(String user) {
        System.out.println("Saving user: " + user);
    }
    
    @Override
    public String getById(String id) {
        System.out.println("Getting user with id: " + id);
        return "User-" + id;
    }
}

// Client code
class DIContainer {
    public static void main(String[] args) {
        System.out.println("=== Dependency Injection ===\n");
        
        // Without DI (tightly coupled)
        System.out.println("--- Without DI (Tightly Coupled) ---");
        // UserServiceImpl service = new UserServiceImpl(); // Creates its own dependencies
        
        // With DI (loosely coupled)
        System.out.println("--- With DI (Loosely Coupled) ---");
        UserRepository repository = new UserRepositoryImpl();
        UserService service = new UserServiceImpl(repository);
        
        service.saveUser("John Doe");
        String user = service.getUser("123");
        System.out.println("Retrieved: " + user);
        
        System.out.println("\nBenefits of DI:");
        System.out.println("1. Loose coupling between components");
        System.out.println("2. Easier to test (can inject mock objects)");
        System.out.println("3. Flexible configuration");
        System.out.println("4. Better maintainability");
    }
}
