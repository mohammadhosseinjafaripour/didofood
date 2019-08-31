package co.silverpath.didofood.amir.model_fake;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;



public class ProvidersKindOfFood {


    @SerializedName("Id")
    @Expose
    private String id;
    @SerializedName("Title")
    @Expose
    private String title;

    @SerializedName("picture")
    @Expose
    private Integer picture;

    public ProvidersKindOfFood(String id, String title,Integer picture) {
        this.id = id;
        this.title = title;
        this.picture = picture;
    }


    public Integer getPicture() {
        return picture;
    }

    public void setPicture(Integer picture) {
        this.picture = picture;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
