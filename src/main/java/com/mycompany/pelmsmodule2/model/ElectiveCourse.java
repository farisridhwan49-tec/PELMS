
package com.mycompany.pelmsmodule2.model;

public class ElectiveCourse extends Course {

    public ElectiveCourse(String courseCode, String courseName) {
        super(courseCode, courseName);
    }

    @Override
    public String getCourseType() {
        return "Elective Course";
    }
}
