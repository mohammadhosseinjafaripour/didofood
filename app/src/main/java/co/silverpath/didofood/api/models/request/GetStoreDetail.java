package co.silverpath.didofood.api.models.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class GetStoreDetail {

    @SerializedName("id")
    @Expose
    private String id;
    @SerializedName("title")
    @Expose
    private String title;
    @SerializedName("rate")
    @Expose
    private String rate;
    @SerializedName("type")
    @Expose
    private String type;
    @SerializedName("logo_url")
    @Expose
    private String logoUrl;
    @SerializedName("vr_url")
    @Expose
    private String vrUrl;
    @SerializedName("has_food_service")
    @Expose
    private Boolean hasFoodService;
    @SerializedName("has_table_service")
    @Expose
    private Boolean hasTableService;
    @SerializedName("address")
    @Expose
    private String address;
    @SerializedName("working_hours")
    @Expose
    private List<WorkingHour> workingHours = null;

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

    public String getRate() {
        return rate;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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

    public Boolean getHasFoodService() {
        return hasFoodService;
    }

    public void setHasFoodService(Boolean hasFoodService) {
        this.hasFoodService = hasFoodService;
    }

    public Boolean getHasTableService() {
        return hasTableService;
    }

    public void setHasTableService(Boolean hasTableService) {
        this.hasTableService = hasTableService;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<WorkingHour> getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(List<WorkingHour> workingHours) {
        this.workingHours = workingHours;
    }

}