package com.mycompany.module4.model;
import java.util.Date;

public abstract class User {
    // Encapsulation: Protected attributes allows inheritance access while restricting public direct access
    protected String name;
    protected String email;
    protected String password;
    protected String phoneNumber;
    protected UserStatus status;

    public User(String name, String email, String password, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.status = UserStatus.PENDING; // Default status
    }

    // Getters and Setters demonstrating encapsulation
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String newPassword) { this.password = newPassword; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    // Polymorphic method to be overridden by subclasses
    public abstract String getStatus();

    public void viewProfile() {
        System.out.println("=== Profile Info ===");
        System.out.println("Name: " + name + " | Email: " + email + " | Status: " + status);
    }

    protected void setStatus(UserStatus status) {
        this.status = status;
    }
}