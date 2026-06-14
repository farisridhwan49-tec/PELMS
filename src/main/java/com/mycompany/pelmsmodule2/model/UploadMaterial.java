
package com.mycompany.pelmsmodule2.model;

public class UploadMaterial {
    private String courseCode;
    private String materialTitle;
    private String fileType;
    private String topic;

    public void browseMaterial() {

        System.out.println(
                "Browsing File...");
    }

    public void uploadMaterial() {

        System.out.println(
                "Uploading File...");
    }

    public void saveMaterial() {

        System.out.println(
                "Material Saved");
    }
}
