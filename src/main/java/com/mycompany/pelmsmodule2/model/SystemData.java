
package com.mycompany.pelmsmodule2.model;

import com.mycompany.pelmsmodule2.model.Course;
import com.mycompany.pelmsmodule2.model.MaterialData;
import java.util.ArrayList;

public class SystemData {
    public static ArrayList<String> topics = new ArrayList<>();
    public static ArrayList<String> fileTypes = new ArrayList<>();
    public static ArrayList<MaterialData> materials = new ArrayList<>();
    public static ArrayList<Course> courses = new ArrayList<>();
    public static String selectedTopic = "";
    public static String selectedCourse = "";
    public static String selectedFileType = "";
    public static String selectedFileName = "";
    public static String selectedFilePath = "";
}
