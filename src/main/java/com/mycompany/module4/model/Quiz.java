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
public class Quiz {
    private String quizID;
    private String title;
    private String description;
    private double totalMarks;
    private Date startDate;
    private Date endDate;

    public Quiz(String quizID, String title, String description, double totalMarks, Date startDate, Date endDate) {
        this.quizID = quizID;
        this.title = title;
        this.description = description;
        this.totalMarks = totalMarks;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public void createQuiz() { System.out.println("Quiz '" + title + "' created successfully."); }
    public void publishQuiz() { System.out.println("Quiz '" + title + "' is now published."); }
    public double getTotalMarks() { return totalMarks; }
    public String getTitle() { return title; }
}
