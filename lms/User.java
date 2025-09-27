// src/lms/User.java
package lms;

public abstract class User {
    private final String username;
    private String password; // In a real app, hash this!
    private final String userId;

    public User(String userId, String username, String password) {
        this.userId = userId;
        this.username = username;
        this.password = password;
    }

    public String getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    // Allow password change if needed
    public void setPassword(String password) {
        this.password = password;
    }

    // Abstract method to be implemented by subclasses
    public abstract String getType();

    @Override
    public String toString() {
        return "ID: " + userId + ", Username: " + username;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return userId.equals(user.userId);
    }

    @Override
    public int hashCode() {
        return userId.hashCode();
    }
}
