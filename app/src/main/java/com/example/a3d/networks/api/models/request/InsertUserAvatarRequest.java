package com.example.a3d.networks.api.models.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class InsertUserAvatarRequest {

    @SerializedName("file_name")
    @Expose
    private String fileName;
    @SerializedName("file_data")
    @Expose
    private String fileData;

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileData() {
        return fileData;
    }

    public void setFileData(String fileData) {
        this.fileData = fileData;
    }

}