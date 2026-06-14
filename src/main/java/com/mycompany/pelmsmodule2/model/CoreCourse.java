
package com.mycompany.pelmsmodule2.model;

public class CoreCourse extends Course {

    public CoreCourse(String courseCode, String courseName) {
        super(courseCode, courseName);
    }

    @Override
    public String getCourseType() {
        return "Core Course";
    }
}
