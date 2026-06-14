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
public class Main {
    public static void main(String[] args) {
        System.out.println("============================================");
        System.out.println("  E-LEARNING SYSTEM RUNTIME DEMONSTRATION   ");
        System.out.println("============================================\n");

        // 1. Array implementation utilizing Polymorphism
        // Storing different subclass objects inside a single abstract parent class array
        User[] platformUsers = new User[2];
        platformUsers[0] = new Student("Alice Smith", "alice@edu.my", "pass123", "0123456789", "S64321", "Computer Science");
        platformUsers[1] = new Lecturer("Dr. John Doe", "johndoe@edu.my", "secure789", "0198765432", "L1002", "Software Engineering");

        System.out.println("--- Processing Platform Users Polymorphically ---");
        for (User user : platformUsers) {
            user.viewProfile();                     // Calls base method
            System.out.println(user.getStatus());    // Polymorphic method invocation resolved at runtime
            System.out.println();
        }

        // 2. Setup Course and Assessments
        Course oodCourse = new Course("C101", "Object-Oriented Design", "CSE3201");
        
        Quiz midTermQuiz = new Quiz("Q1", "Midterm Exam", "Covers OOP fundamentals", 50.0, new Date(), new Date());
        // What you have right now (causes the error):
        Assignment projectDoc = new Assignment("A1", "System Architecture Report", "Submit UML Diagrams", new Date(), 100.0);
        
        oodCourse.addQuiz(midTermQuiz);
        oodCourse.addAssignment(projectDoc);
        
        System.out.println("--- Academic Module Setup ---");
        midTermQuiz.createQuiz();
        projectDoc.createAssignment();
        System.out.println();

        // 3. Simulating Student Submission and Lecturer Grading Execution
        System.out.println("--- Simulation: Submission & Grading Pipeline ---");
        
        // Student actions
        QuizSubmission aliceQuizSub = new QuizSubmission("SUB_Q_001", 45.5);
        aliceQuizSub.submitQuiz();
        
        AssignmentSubmission aliceAsgSub = new AssignmentSubmission("SUB_A_001", "OOD_Project_v1.pdf");
        aliceAsgSub.uploadAssignment();
        
        // Lecturer actions
        Grade quizGrade = new Grade("GR_01", aliceQuizSub.getScore());
        quizGrade.calculateGrade();
        
        Feedback quizFeedback = new Feedback("FB_01", "Excellent conceptual application. Minor notation error.");
        quizGrade.setFeedback(quizFeedback);
        quizFeedback.addFeedback();
        
        quizGrade.publishGrade();
        aliceQuizSub.setGrade(quizGrade);

        System.out.println("\n============================================");
        System.out.println("         DEMONSTRATION RUN COMPLETE         ");
        System.out.println("============================================");
    }
}