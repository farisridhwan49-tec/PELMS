/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.module4.model;

/**
 *
 * @author admin
 */
// Grade.java
public class Grade {
    private String gradeID;
    private double marks;
    private String publishStatus;
    private Feedback feedback; // Composition relationship

    public Grade(String gradeID, double marks) {
        this.gradeID = gradeID;
        this.marks = marks;
        this.publishStatus = "DRAFT";
    }

    public void calculateGrade() {
        System.out.println("Calculating final scale structure for raw mark: " + marks);
    }

    public void publishGrade() {
        this.publishStatus = "PUBLISHED";
        System.out.println("Grade " + gradeID + " Status set to: " + publishStatus);
    }

    public void setFeedback(Feedback feedback) { this.feedback = feedback; }
    public double getMarks() { return marks; }
}
