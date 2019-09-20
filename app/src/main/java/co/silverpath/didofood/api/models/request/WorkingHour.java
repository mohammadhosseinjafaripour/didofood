package co.silverpath.didofood.api.models.request;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class WorkingHour {

    @SerializedName("day_of_week")
    @Expose
    private Integer dayOfWeek;
    @SerializedName("display_day_of_week")
    @Expose
    private String displayDayOfWeek;
    @SerializedName("open_time")
    @Expose
    private Integer openTime;
    @SerializedName("close_time")
    @Expose
    private Integer closeTime;
    @SerializedName("display_open_time")
    @Expose
    private String displayOpenTime;
    @SerializedName("display_close_time")
    @Expose
    private String displayCloseTime;

    public Integer getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(Integer dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public String getDisplayDayOfWeek() {
        return displayDayOfWeek;
    }

    public void setDisplayDayOfWeek(String displayDayOfWeek) {
        this.displayDayOfWeek = displayDayOfWeek;
    }

    public Integer getOpenTime() {
        return openTime;
    }

    public void setOpenTime(Integer openTime) {
        this.openTime = openTime;
    }

    public Integer getCloseTime() {
        return closeTime;
    }

    public void setCloseTime(Integer closeTime) {
        this.closeTime = closeTime;
    }

    public String getDisplayOpenTime() {
        return displayOpenTime;
    }

    public void setDisplayOpenTime(String displayOpenTime) {
        this.displayOpenTime = displayOpenTime;
    }

    public String getDisplayCloseTime() {
        return displayCloseTime;
    }

    public void setDisplayCloseTime(String displayCloseTime) {
        this.displayCloseTime = displayCloseTime;
    }

}