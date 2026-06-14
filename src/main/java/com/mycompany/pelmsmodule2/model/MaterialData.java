
package com.mycompany.pelmsmodule2.model;

public class MaterialData {

    private String course;
    private String topic;
    private String fileType;
    private String materialTitle;
    private String fileName;
    private String filePath;

    public MaterialData(
            String course,
            String topic,
            String fileType,
            String materialTitle,
            String fileName,
            String filePath) {

        this.course = course;
        this.topic = topic;
        this.fileType = fileType;
        this.materialTitle = materialTitle;
        this.fileName = fileName;
        this.filePath = filePath;

    }

    public String getCourse() {
        return course;
    }

    public String getTopic() {
        return topic;
    }

    public String getFileType() {
        return fileType;
    }

    public String getMaterialTitle() {
        return materialTitle;
    }

    public String getFileName() {
        return fileName;
    }

    public String getFilePath() {
        return filePath;
    }
}
