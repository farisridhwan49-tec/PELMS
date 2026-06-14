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
public class QuizSubmission {
    private String submissionID;
    private Date submitDate;
    private double score;
    private String status;
    private Grade grade; // Associated Grade object

    public QuizSubmission(String submissionID, double score) {
        this.submissionID = submissionID;
        this.submitDate = new Date();
        this.score = score;
        this.status = "SUBMITTED";
    }

    public void submitQuiz() { System.out.println("Quiz submission " + submissionID + " saved."); }
    public void setGrade(Grade grade) { this.grade = grade; }
    public double getScore() { return score; }
}