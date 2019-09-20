package co.silverpath.didofood.api.models.result;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Store {

    @SerializedName("id")
    @Expose
    private Integer id;
    @SerializedName("title")
    @Expose
    private String title;
    @SerializedName("title_en")
    @Expose
    private String titleEn;
    @SerializedName("rate")
    @Expose
    private Double rate;
    @SerializedName("type_description")
    @Expose
    private String typeDescription;
    @SerializedName("is_vr_support")
    @Expose
    private Boolean isVrSupport;
    @SerializedName("is_ar_support")
    @Expose
    private Boolean isArSupport;
    @SerializedName("logo_url")
    @Expose
    private String logoUrl;
    @SerializedName("vr_url")
    @Expose
    private String vrUrl;
    @SerializedName("vr_url_file_type")
    @Expose
    private Integer vrUrlFileType;

    public Integer getVrUrlFileType() {
        return vrUrlFileType;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitleEn() {
        return titleEn;
    }

    public void setTitleEn(String titleEn) {
        this.titleEn = titleEn;
    }

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }

    public String getTypeDescription() {
        return typeDescription;
    }

    public void setTypeDescription(String typeDescription) {
        this.typeDescription = typeDescription;
    }

    public Boolean getIsVrSupport() {
        return isVrSupport;
    }

    public void setIsVrSupport(Boolean isVrSupport) {
        this.isVrSupport = isVrSupport;
    }

    public Boolean getIsArSupport() {
        return isArSupport;
    }

    public void setIsArSupport(Boolean isArSupport) {
        this.isArSupport = isArSupport;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getVrUrl() {
        return vrUrl;
    }

    public void setVrUrl(String vrUrl) {
        this.vrUrl = vrUrl;
    }

}