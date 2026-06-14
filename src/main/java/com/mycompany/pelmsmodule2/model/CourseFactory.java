
package com.mycompany.pelmsmodule2.model;

public class CourseFactory {

    public static Course createCourse(
            String type,
            String courseCode,
            String courseName) {

        switch(type.toLowerCase()) {

        case "core":
            return new CoreCourse(courseCode, courseName);

        case "elective":
            return new ElectiveCourse(courseCode, courseName);

        case "programming":
            return new ProgrammingCourse(courseCode, courseName);

        default:
            throw new IllegalArgumentException("Invalid course type");
        }
    }
}