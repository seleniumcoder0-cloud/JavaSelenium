package c;

import java.io.Serializable;

class UserProfile implements Serializable {
    // 4. serialVersionUID - Version control for the class
    private static final long serialVersionUID = 1L;

    String username;
    String email;

    // 5. transient keyword - This will NOT be saved/serialized
    transient String password;

    public UserProfile(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

    @Override
    public String toString() {
        return "User: " + username + " | Email: " + email + " | Password (transient): " + password;
    }
}
