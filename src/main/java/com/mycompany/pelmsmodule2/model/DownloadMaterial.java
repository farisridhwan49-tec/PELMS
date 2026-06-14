
package com.mycompany.pelmsmodule2.model;

public class DownloadMaterial extends ViewCourseContent {

    public void downloadMaterial() {

        System.out.println(
                "Downloading Material...");
    }

    @Override
    public void displayMaterials() {

        System.out.println(
                "Displaying Downloadable Materials...");
    }
}
