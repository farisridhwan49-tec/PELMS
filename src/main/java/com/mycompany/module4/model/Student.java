package com.mycompany.module4.model;
public class Student extends User { // Inheritance Extraction
    private String matricNumber;
    private String program;

    public Student(String name, String email, String password, String phoneNumber, String matricNumber, String program) {
        super(name, email, password, phoneNumber);
        this.matricNumber = matricNumber;
        this.program = program;
        this.setStatus(UserStatus.ACTIVE); // Auto-activating for demo purposes
    }

    // Polymorphism: Overriding the abstract method
    @Override
    public String getStatus() {
        return "Student Status: " + this.status + " (Matric: " + matricNumber + ", Program: " + program + ")";
    }
}