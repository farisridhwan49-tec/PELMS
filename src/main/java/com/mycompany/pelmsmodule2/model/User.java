
package com.mycompany.pelmsmodule2.model;

public abstract class User {
    protected String name;
    protected String email;
    protected String password;
    protected String phoneNumber;

    public User(String name,
                String email,
                String password,
                String phoneNumber) {

        this.name = name;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public abstract String getStatus();
}