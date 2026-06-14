package com.mycompany.module4.model;
import java.util.Date;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
public class Feedback {
    private String feedbackID;
    private String comments;
    private Date feedbackDate;

    public Feedback(String feedbackID, String comments) {
        this.feedbackID = feedbackID;
        this.comments = comments;
        this.feedbackDate = new Date();
    }

    public void addFeedback() { System.out.println("Feedback added: \"" + comments + "\""); }
    public void updateFeedback() { System.out.println("Feedback system updated."); }
}
