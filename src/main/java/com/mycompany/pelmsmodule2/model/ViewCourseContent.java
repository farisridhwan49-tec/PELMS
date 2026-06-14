
package com.mycompany.pelmsmodule2.model;

public class ViewCourseContent {
    protected String courseCode;
    protected String materialTitle;
    protected String fileType;
    protected String topic;

    public void displayMaterials() {

        System.out.println(
                "Displaying Materials...");
    }

    public void retrieveMaterials() {

        System.out.println(
                "Retrieving Materials...");
    }
}