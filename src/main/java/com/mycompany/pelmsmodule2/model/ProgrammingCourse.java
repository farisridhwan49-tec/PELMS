
package com.mycompany.pelmsmodule2.model;

public class ProgrammingCourse extends Course {

    public ProgrammingCourse(String courseCode, String courseName) {
        super(courseCode, courseName);
    }

    @Override
    public String getCourseType() {
        return "Programming Course";
    }
}
