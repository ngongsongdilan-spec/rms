import java.io.*;
import java.util.*;

public class Account {

    private int id;
    private String username;
    private String password;
    private static int idCounter = 1;
    private static List<Account> allAccounts = new ArrayList<>();

    public Account() {
        this.id = idCounter++;
        allAccounts.add(this);
    }

    public Account(String username, String password) {
        this();
        this.username = username;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password == null || password.length() < 4) {
            throw new IllegalArgumentException("Password must be at least 4 characters");
        }
        this.password = password;
    }

    public boolean login(String username, String password) {
        try {
            if (this.username.equals(username) && this.password.equals(password)) {
                System.out.println("[Account] Login successful for " + username);
                return true;
            }
            System.out.println("[Account] Login failed for " + username);
            return false;
        } catch (NullPointerException e) {
            System.out.println("[Account] Login error: " + e.getMessage());
            return false;
        }
    }

    public void checkInfos() {
        System.out.println("[Account] ID: " + id + ", Username: " + username);
    }

    public static List<Account> getAllAccounts() {
        return Collections.unmodifiableList(allAccounts);
    }

    @Override
    public String toString() {
        return "Account{id=" + id + ", username='" + username + "'}";
    }
}
