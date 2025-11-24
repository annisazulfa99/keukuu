package model;

import java.util.UUID;

public class User {
    private UUID uid;
    private String username;
    private String password;

    public User(String username, String password) {
        this.uid = UUID.randomUUID();
        this.username = username;
        this.password = password;
    }

    public User(UUID uid, String username, String password) {
        this.uid = uid;
        this.username = username;
        this.password = password;
    }

    public UUID getUid() {
        return uid;
    }

    public void setUid(UUID uid) {
        this.uid = uid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}