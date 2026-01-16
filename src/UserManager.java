import java.util.HashMap;
import java.util.Map;

/**
 * UserManager - Singleton Pattern
 * Manages user registration, login, and current user session
 */
public class UserManager {
    private static UserManager instance;
    private Map<String, User> users;
    private User currentUser;

    private UserManager() {
        users = new HashMap<>();
    }

    public static synchronized UserManager getInstance() {
        if (instance == null) {
            instance = new UserManager();
        }
        return instance;
    }

    public void register(String username, String password) {
        if (users.containsKey(username)) {
            System.out.println("User already exists.");
            return;
        }
        users.put(username, new User(username, password));
        System.out.println("User registered successfully.");
    }

    public boolean login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.validatePassword(password)) {
            currentUser = user;
            System.out.println("Login successful.");
            return true;
        }
        System.out.println("Invalid credentials.");
        return false;
    }

    public void logout() {
        currentUser = null;
        System.out.println("Logged out.");
    }

    public User getCurrentUser() {
        return currentUser;
    }
}
