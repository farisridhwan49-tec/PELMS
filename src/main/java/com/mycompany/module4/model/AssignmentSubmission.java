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
public class AssignmentSubmission {
    private String submissionID;
    private String fileName;
    private Date submitDate;
    private String status;
    private Grade grade; // Associated Grade object

    public AssignmentSubmission(String submissionID, String fileName) {
        this.submissionID = submissionID;
        this.fileName = fileName;
        this.submitDate = new Date();
        this.status = "SUBMITTED";
    }

    public void uploadAssignment() { System.out.println("File " + fileName + " uploaded successfully."); }
    public void editSubmission() { System.out.println("Submission " + submissionID + " updated."); }
    public void setGrade(Grade grade) { this.grade = grade; }
}