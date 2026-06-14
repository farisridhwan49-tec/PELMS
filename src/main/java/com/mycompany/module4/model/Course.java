/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.module4.model;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author admin
 */
public class Course {
    private String courseID;
    private String courseName;
    private String courseCode;
    
    // Aggregation/Composition storage tracking Assessments
    private List<Quiz> quizzes;
    private List<Assignment> assignments;

    public Course(String courseID, String courseName, String courseCode) {
        this.courseID = courseID;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.quizzes = new ArrayList<>();
        this.assignments = new ArrayList<>();
    }

    public void addQuiz(Quiz quiz) { quizzes.add(quiz); }
    public void addAssignment(Assignment assignment) { assignments.add(assignment); }
    
    public String getCourseName() { return courseName; }
    public String getCourseCode() { return courseCode; }
}