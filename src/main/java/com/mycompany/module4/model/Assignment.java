/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.module4.model;
import java.util.Date;
/**
 *
 * @author admin
 */
public class Assignment {
    private String assignmentID;
    private String title;
    private String description;
    private Date dueDate;
    private double totalMarks;

    public Assignment(String assignmentID, String title, String description, Date dueDate, double totalMarks) {
        this.assignmentID = assignmentID;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.totalMarks = totalMarks;
    }

    public void createAssignment() { System.out.println("Assignment '" + title + "' created successfully."); }
    public void publishAssignment() { System.out.println("Assignment '" + title + "' is now published."); }
    public double getTotalMarks() { return totalMarks; }
    public String getTitle() { return title; }
}