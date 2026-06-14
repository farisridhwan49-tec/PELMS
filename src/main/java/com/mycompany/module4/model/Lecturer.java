/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.module4.model;

/**
 *
 * @author admin
 */
public class Lecturer extends User { // Inheritance Extraction
    private String staffID;
    private String department;

    public Lecturer(String name, String email, String password, String phoneNumber, String staffID, String department) {
        super(name, email, password, phoneNumber);
        this.staffID = staffID;
        this.department = department;
        this.setStatus(UserStatus.ACTIVE);
    }

    // Polymorphism: Overriding the abstract method
    @Override
    public String getStatus() {
        return "Lecturer Status: " + this.status + " (Staff ID: " + staffID + ", Dept: " + department + ")";
    }
}
